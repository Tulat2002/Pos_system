package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.*;
import com.devanktu.pos_system.domain.enums.PaymentType;
import com.devanktu.pos_system.payload.dto.ShiftReportDto;
import com.devanktu.pos_system.repository.OrderRepository;
import com.devanktu.pos_system.repository.RefundRepository;
import com.devanktu.pos_system.repository.ShiftReportRepository;
import com.devanktu.pos_system.repository.UserRepository;
import com.devanktu.pos_system.service.ShiftReportService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.ShiftReportMapper;
import com.razorpay.Payment;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ShiftReportServiceImpl implements ShiftReportService {

    private final ShiftReportRepository shiftReportRepository;
    private final UserService userService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final RefundRepository refundRepository;

    public ShiftReportServiceImpl(ShiftReportRepository shiftReportRepository, UserService userService, UserRepository userRepository, OrderRepository orderRepository, RefundRepository refundRepository) {
        this.shiftReportRepository = shiftReportRepository;
        this.userService = userService;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.refundRepository = refundRepository;
    }

//    @Override
//    public ShiftReportDto startShift(Long cashierId, Long branchId, Instant shiftStart) throws Exception {
//        User currentUser = this.userService.getCurrentUser();
//        shiftStart = Instant.now();
//        Instant startOfDay = shiftStart.withHour(0).withMinite(0).withSecond(0);
//        Instant endOfDay = shiftStart.withHour(23).withMinite(59).withSecond(59);
//        Optional<ShiftReport> existing = this.shiftReportRepository.findByCashierAndShiftStartBetween(currentUser, startOfDay, endOfDay);
//        if (existing.isPresent()) {
//            throw new Exception("Shift report already started today");
//        }
//        Branch branch = currentUser.getBranch();
//        ShiftReport shiftReport = ShiftReport.builder()
//                .cashier(currentUser)
//                .shiftStart(shiftStart)
//                .build();
//        ShiftReport saved = this.shiftReportRepository.save(shiftReport);
//        return ShiftReportMapper.toDto(saved);
//    }

    @Override
    public ShiftReportDto startShift(Long cashierId, Long branchId, Instant shiftStart) throws Exception {
        User currentUser = this.userService.getCurrentUser();

        // Set thời gian bắt đầu shift là hiện tại
        shiftStart = Instant.now();

        ZoneId zone = ZoneId.systemDefault();
        LocalDate today = shiftStart.atZone(zone).toLocalDate();

        Instant startOfDay = today.atStartOfDay(zone).toInstant();
        Instant endOfDay = today.plusDays(1).atStartOfDay(zone).toInstant();

        Optional<ShiftReport> existing =
                this.shiftReportRepository.findByCashierAndShiftStartBetween(currentUser, startOfDay, endOfDay);

        if (existing.isPresent()) {
            throw new Exception("Shift report already started today");
        }

        ShiftReport shiftReport = ShiftReport.builder()
                .cashier(currentUser)
                .shiftStart(shiftStart)
                .build();

        ShiftReport saved = this.shiftReportRepository.save(shiftReport);
        return ShiftReportMapper.toDto(saved);
    }

    @Override
    public ShiftReportDto endShift(Long shiftReportId, Instant shiftEnd) throws Exception {
        User currentUser = this.userService.getCurrentUser();
        ShiftReport shiftReport = this.shiftReportRepository.findTopByCashierAndShiftEndIsNullOrderByShiftStartDesc(currentUser)
                .orElseThrow(() -> new Exception("shift not found."));
        shiftReport.setShiftEnd(shiftEnd);
        List<Refund> refunds = this.refundRepository
                .findByCashierIdAndCreatedAtBetween(currentUser.getId(), shiftReport.getShiftStart(), shiftReport.getShiftEnd());
        double totalRefunds = refunds.stream().mapToDouble(refund -> refund.getAmount() != null ? refund.getAmount() : 0.0).sum();

        List<Order> orders = this.orderRepository
                .findByCashierAndCreatedAtBetween(currentUser, shiftReport.getShiftStart(), shiftReport.getShiftEnd());
        double totalSales = orders.stream().mapToDouble(Order::getTotalAmount).sum();
        int totalOrders = orders.size();

        double netSales = totalSales - totalRefunds;

        shiftReport.setTotalRefunds(totalRefunds);
        shiftReport.setTotalSales(totalSales);
        shiftReport.setTotalOrders(totalOrders);
        shiftReport.setNetSale(netSales);
        shiftReport.setRecentOrders(getRecentOrder(orders));
        shiftReport.setTotalSellingProducts(getTopSellingProducts(orders));
        shiftReport.setPaymentSummaries(getPaymentSummaries(orders, totalSales));
        shiftReport.setRefunds(refunds);
        ShiftReport saved = this.shiftReportRepository.save(shiftReport);
        return ShiftReportMapper.toDto(saved);
    }

    @Override
    public ShiftReportDto getShiftReportById(Long id) throws Exception {
        return this.shiftReportRepository.findById(id).map(ShiftReportMapper::toDto)
                .orElseThrow(() -> new Exception("Shift not found with givent id " + id));
    }

    @Override
    public List<ShiftReportDto> getAllShiftReports() {
        List<ShiftReport> shiftReports = this.shiftReportRepository.findAll();
        return shiftReports.stream().map(ShiftReportMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ShiftReportDto> getShiftReportsByBranchId(Long branchId) {
        List<ShiftReport> reports = this.shiftReportRepository.findByBranchId(branchId);
        return reports.stream().map(ShiftReportMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ShiftReportDto> getShiftReportsByCashierId(Long cashierId) {
        List<ShiftReport> reports = this.shiftReportRepository.findByCashierId(cashierId);
        return reports.stream().map(ShiftReportMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ShiftReportDto getCurrentShiftProgress(Long cashierId) throws Exception {
        User currentUser = this.userService.getCurrentUser();
        ShiftReport shiftReport = this.shiftReportRepository.findTopByCashierAndShiftEndIsNullOrderByShiftStartDesc(currentUser)
                .orElseThrow(() -> new Exception("No active shift found for cashier"));
        Instant now = Instant.now();
        List<Order> orders = this.orderRepository
                .findByCashierAndCreatedAtBetween(currentUser, shiftReport.getShiftStart(), now);
        List<Refund> refunds = this.refundRepository
                .findByCashierIdAndCreatedAtBetween(currentUser.getId(), shiftReport.getShiftStart(), shiftReport.getShiftEnd());
        double totalRefunds = refunds.stream().mapToDouble(refund -> refund.getAmount() != null ? refund.getAmount() : 0.0).sum();
        double totalSales = orders.stream().mapToDouble(Order::getTotalAmount).sum();
        int totalOrders = orders.size();
        double netSales = totalSales - totalRefunds;

        shiftReport.setTotalRefunds(totalRefunds);
        shiftReport.setTotalSales(totalSales);
        shiftReport.setTotalOrders(totalOrders);
        shiftReport.setNetSale(netSales);
        shiftReport.setRecentOrders(getRecentOrder(orders));
        shiftReport.setTotalSellingProducts(getTopSellingProducts(orders));
        shiftReport.setPaymentSummaries(getPaymentSummaries(orders, totalSales));
        shiftReport.setRefunds(refunds);
        ShiftReport saved = this.shiftReportRepository.save(shiftReport);
        return ShiftReportMapper.toDto(shiftReport);
    }

    @Override
    public ShiftReportDto getShiftByCashierAndDate(Long cashierId, Instant date) throws Exception {
        User cashier = this.userRepository.findById(cashierId)
                .orElseThrow(() -> new Exception("Cashier not found: " + cashierId));

        ZoneId zone = ZoneId.systemDefault();
        LocalDate localDate = date.atZone(zone).toLocalDate();

        Instant start = localDate.atStartOfDay(zone).toInstant();
        Instant end = localDate.plusDays(1).atStartOfDay(zone).minusSeconds(1).toInstant();

        ShiftReport report = this.shiftReportRepository
                .findByCashierAndShiftStartBetween(cashier, start, end)
                .orElseThrow(() -> new Exception("Shift not found for this date"));

        return ShiftReportMapper.toDto(report);
    }

    private List<PaymentSummary> getPaymentSummaries(List<Order> orders, double totalSales) {
        Map<PaymentType, List<Order>> grouped = orders.stream()
                .collect(Collectors.groupingBy(order -> order.getPaymentType() != null
                        ? order.getPaymentType() : PaymentType.CASH));
        List<PaymentSummary> summaries = new ArrayList<>();
        for (Map.Entry<PaymentType, List<Order>> entry : grouped.entrySet()) {
            double amount = entry.getValue().stream().mapToDouble(Order::getTotalAmount).sum();
            int transactions = entry.getValue().size();
            double percent = (amount / totalSales) * 100;

            PaymentSummary ps = new PaymentSummary();
            ps.setType(entry.getKey());
            ps.setTotalAmount(amount);
            ps.setTransactionCount(transactions);
            ps.setPercentage(percent);
            summaries.add(ps);
        }
        return summaries;
    }

    private List<Product> getTopSellingProducts(List<Order> orders) {
        Map<Product, Integer> productSellingMap = new HashMap<>();
        for (Order order : orders) {
            for (OrderItem item : order.getItems()) {
                Product product = item.getProduct();
                productSellingMap.put(product, productSellingMap.getOrDefault(product, 0) + item.getQuantity());
            }
        }
        return productSellingMap.entrySet()
                .stream().sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(5).map(Map.Entry::getKey).collect(Collectors.toList());
    }

    private List<Order> getRecentOrder(List<Order> orders) {
        return orders.stream().sorted(Comparator.comparing(Order::getCreatedAt)
                .reversed()).limit(5).collect(Collectors.toList());
    }
}
