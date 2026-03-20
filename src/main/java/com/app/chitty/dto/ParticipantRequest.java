package com.app.chitty.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ParticipantRequest {
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Phone is required")
    private String phone;
    private String email;
}
