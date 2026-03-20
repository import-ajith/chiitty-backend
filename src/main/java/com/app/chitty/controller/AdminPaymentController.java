package com.app.chitty.controller;

import com.app.chitty.dto.PaymentDto;
import com.app.chitty.dto.PaymentRequest;
import com.app.chitty.dto.WebResponse;
import com.app.chitty.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/payments")
@RequiredArgsConstructor
public class AdminPaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public WebResponse<List<PaymentDto>> getAllPayments() {
        return WebResponse.success(paymentService.getAllPayments());
    }

    @PostMapping("/mark")
    public WebResponse<PaymentDto> markPayment(@RequestBody @Valid PaymentRequest request) {
        return WebResponse.success(paymentService.markPayment(request));
    }
}
