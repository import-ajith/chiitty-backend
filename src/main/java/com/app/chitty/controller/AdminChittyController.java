package com.app.chitty.controller;

import com.app.chitty.dto.ChittyRequest;
import com.app.chitty.dto.WebResponse;
import com.app.chitty.entity.Chitty;
import com.app.chitty.service.ChittyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/chitty")
@RequiredArgsConstructor
public class AdminChittyController {

    private final ChittyService chittyService;

    @GetMapping
    public WebResponse<Chitty> getChittyDetails() {
        return WebResponse.success(chittyService.getChittyDetails());
    }

    @PostMapping
    public WebResponse<Chitty> saveOrUpdateChitty(@RequestBody @Valid ChittyRequest request) {
        return WebResponse.success(chittyService.saveOrUpdateChitty(request));
    }
}
