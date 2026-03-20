package com.app.chitty.service;

import com.app.chitty.dto.ParticipantDetailsDto;
import com.app.chitty.dto.ParticipantRequest;
import com.app.chitty.entity.Chitty;
import com.app.chitty.entity.Participant;
import com.app.chitty.entity.Payment;
import com.app.chitty.repository.DrawRepository;
import com.app.chitty.repository.ParticipantRepository;
import com.app.chitty.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final PaymentRepository paymentRepository;
    private final DrawRepository drawRepository;
    private final ChittyService chittyService;

    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }

    public Page<Participant> getParticipantsPage(String search, int page, int size, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by("name").descending()
                : Sort.by("name").ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        String term = search == null ? "" : search.trim();
        return participantRepository.searchByNameOrPhone(term, pageable);
    }

    public Participant getParticipantById(Long id) {
        return participantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Participant not found"));
    }

    public Participant getParticipantByToken(String token) {
        return participantRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));
    }

    public ParticipantDetailsDto getParticipantDetails(String token) {
        Participant participant = getParticipantByToken(token);
        List<Payment> payments = paymentRepository.findByParticipantId(participant.getId());
        Chitty chitty = chittyService.getChittyDetails();
        
        long paidMonths = payments.stream().filter(Payment::isPaid).count();
        double monthlyAmount = chitty != null && chitty.getMonthlyAmount() != null ? chitty.getMonthlyAmount() : 0.0;
        double totalPaid = paidMonths * monthlyAmount;
        double finalSettlement = 0.0;
        
        if (chitty != null && chitty.getDuration() != null) {
            boolean chittyCompleted = drawRepository.count() >= chitty.getDuration();
            if (chittyCompleted && !participant.isHasWon()) {
                finalSettlement = totalPaid - monthlyAmount;
            }
        }
        
        return ParticipantDetailsDto.builder()
                .id(participant.getId())
                .name(participant.getName())
                .hasWon(participant.isHasWon())
                .winMonth(participant.getWinMonth())
                .totalPaid(totalPaid)
                .finalSettlement(finalSettlement)
                .paymentHistory(payments)
                .build();
    }

    @Transactional
    public Participant addParticipant(ParticipantRequest request) {
        Participant participant = new Participant();
        participant.setName(request.getName());
        participant.setPhone(request.getPhone());
        participant.setEmail(request.getEmail());
        return participantRepository.save(participant);
    }

    @Transactional
    public Participant updateParticipant(Long id, ParticipantRequest request) {
        Participant existing = getParticipantById(id);
        existing.setName(request.getName());
        existing.setPhone(request.getPhone());
        existing.setEmail(request.getEmail());
        return participantRepository.save(existing);
    }

    @Transactional
    public void deleteParticipant(Long id) {
        participantRepository.deleteById(id);
    }
}
