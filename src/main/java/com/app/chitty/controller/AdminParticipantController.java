package com.app.chitty.controller;

import com.app.chitty.dto.ParticipantRequest;
import com.app.chitty.dto.WebResponse;
import com.app.chitty.entity.Participant;
import com.app.chitty.service.ParticipantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/participants")
@RequiredArgsConstructor
public class AdminParticipantController {

    private final ParticipantService participantService;

    @GetMapping
    public WebResponse<List<Participant>> getAllParticipants() {
        return WebResponse.success(participantService.getAllParticipants());
    }

    @GetMapping("/page")
    public WebResponse<Page<Participant>> getParticipantsPage(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return WebResponse.success(participantService.getParticipantsPage(search, page, size, sortDir));
    }

    @PostMapping
    public WebResponse<Participant> addParticipant(@RequestBody @Valid ParticipantRequest request) {
        return WebResponse.success(participantService.addParticipant(request));
    }

    @PutMapping("/{id}")
    public WebResponse<Participant> updateParticipant(@PathVariable Long id, @RequestBody @Valid ParticipantRequest request) {
        return WebResponse.success(participantService.updateParticipant(id, request));
    }

    @DeleteMapping("/{id}")
    public WebResponse<String> deleteParticipant(@PathVariable Long id) {
        participantService.deleteParticipant(id);
        return WebResponse.success("Participant deleted successfully");
    }
}
