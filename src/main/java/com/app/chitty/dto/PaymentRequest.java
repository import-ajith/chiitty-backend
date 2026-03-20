package com.app.chitty.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class PaymentRequest {
    @NotNull
    private Long participantId;
    @NotNull
    private Integer monthNumber;
    @NotNull
    private Boolean paid;
}
