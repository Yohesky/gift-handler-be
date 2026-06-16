package com.gifts.handler.domain.shared;

import lombok.Getter;

@Getter
public class EntityResponse<T> {
    private T data;
    private ErrorDetail error;

    private EntityResponse(T data, ErrorDetail error) {
        this.data = data;
        this.error = error;
    }

    public static <T> EntityResponse<T> success(T data) {
        return new EntityResponse<>(data, null);
    }

    public static <T> EntityResponse<T> error(String code, String message) {
        return new EntityResponse<>(null, new ErrorDetail(code, message));
    }
}
