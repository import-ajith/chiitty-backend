package com.app.chitty.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

@Data
public class ChittyRequest {
    private String name;
    @NotNull
    @Min(1)
    private Double monthlyAmount;
    @NotNull
    @Min(1)
    private Integer duration;
    @NotNull
    @Min(1)
    private Integer totalMembers;

    @Min(1)
    private Integer startMonth; // 1=Jan ... 12=Dec (optional, defaults to 1)
}
