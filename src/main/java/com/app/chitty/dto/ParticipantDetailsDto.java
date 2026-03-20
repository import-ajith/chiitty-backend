package com.app.chitty.dto;

import com.app.chitty.entity.Payment;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ParticipantDetailsDto {
    private Long id;
    private String name;
    private boolean hasWon;
    private Integer winMonth;
    private Double totalPaid;
    private Double finalSettlement;
    private List<Payment> paymentHistory;
}
