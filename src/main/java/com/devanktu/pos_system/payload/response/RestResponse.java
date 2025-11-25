package com.devanktu.pos_system.payload.response;

import lombok.Data;

@Data
public class RestResponse<T>{
    private int statusCode;
    private String error;
    private Object message;
    private T data;

}
