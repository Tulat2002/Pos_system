package com.devanktu.pos_system.util.exception;

import com.devanktu.pos_system.payload.response.RestResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(value = {
            UsernameNotFoundException.class,
            UserException.class,
            StoreException.class
    })
    public ResponseEntity<RestResponse<Object>> handleUserException(UserException userException) {
        RestResponse<Object> response = new RestResponse<Object>();
        response.setStatusCode(HttpStatus.BAD_REQUEST.value());
        response.setMessage(userException.getMessage());
        response.setError("Exception occurs...");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

}
