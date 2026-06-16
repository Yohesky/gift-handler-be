package com.gifts.handler.domain.shared;

import lombok.Getter;

@Getter
public class ErrorDetail {
    private String code;
    private String message;

    public ErrorDetail(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
