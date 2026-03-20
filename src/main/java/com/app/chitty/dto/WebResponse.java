package com.app.chitty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Optional;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WebResponse<T> {
    private boolean success;
    private String message;
    private T data;
    
    public static <T> WebResponse<T> success(T data) {
        return new WebResponse<>(true, "Success", data);
    }
    
    public static <T> WebResponse<T> error(String message) {
        return new WebResponse<>(false, message, null);
    }
}
