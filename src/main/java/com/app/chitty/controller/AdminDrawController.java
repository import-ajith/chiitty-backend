package com.app.chitty.controller;

import com.app.chitty.dto.WebResponse;
import com.app.chitty.entity.Draw;
import com.app.chitty.service.DrawService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/draws")
@RequiredArgsConstructor
public class AdminDrawController {

    private final DrawService drawService;

    @GetMapping
    public WebResponse<List<Draw>> getDrawHistory() {
        return WebResponse.success(drawService.getDrawHistory());
    }

    @PostMapping("/run")
    public WebResponse<Draw> runDraw(@RequestParam Integer monthNumber) {
        return WebResponse.success(drawService.runDraw(monthNumber));
    }
}
