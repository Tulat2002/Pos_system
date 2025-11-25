package com.devanktu.pos_system.domain;

import com.devanktu.pos_system.domain.enums.PaymentType;
import lombok.Data;

@Data
public class PaymentSummary {

    private PaymentType type;
    private Double totalAmount;
    private int transactionCount;
    private double percentage;

}
