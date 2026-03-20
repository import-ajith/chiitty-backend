package com.app.chitty.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {
    private Long id;
    private Long participantId;
    private String participantName;
    private String participantPhone;
    private Integer monthNumber;
    private boolean paid;
}
