package com.app.chitty.controller;

import com.app.chitty.dto.ParticipantDetailsDto;
import com.app.chitty.dto.WebResponse;
import com.app.chitty.service.ParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/participant")
@RequiredArgsConstructor
public class PublicParticipantController {

    private final ParticipantService participantService;

    @GetMapping("/{token}")
    public WebResponse<ParticipantDetailsDto> getParticipantDetails(@PathVariable String token) {
        return WebResponse.success(participantService.getParticipantDetails(token));
    }
}
