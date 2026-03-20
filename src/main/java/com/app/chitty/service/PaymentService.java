package com.app.chitty.service;

import com.app.chitty.dto.PaymentDto;
import com.app.chitty.dto.PaymentRequest;
import com.app.chitty.entity.Participant;
import com.app.chitty.entity.Payment;
import com.app.chitty.repository.ParticipantRepository;
import com.app.chitty.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final ParticipantRepository participantRepository;

    @Transactional
    public PaymentDto markPayment(PaymentRequest request) {
        Participant participant = participantRepository.findById(request.getParticipantId())
                .orElseThrow(() -> new IllegalArgumentException("Participant not found"));

        if (participant.isHasWon() && participant.getWinMonth() != null && participant.getWinMonth() < request.getMonthNumber()) {
            throw new IllegalArgumentException("Participant has already won in month " + participant.getWinMonth() + " and is exempt from future payments");
        }

        Payment payment = paymentRepository.findByParticipantIdAndMonthNumber(request.getParticipantId(), request.getMonthNumber())
                .orElse(new Payment());

        payment.setParticipant(participant);
        payment.setMonthNumber(request.getMonthNumber());
        payment.setPaid(request.getPaid());

        Payment saved = paymentRepository.save(payment);
        return toDto(saved, participant);
    }

    @Transactional(readOnly = true)
    public List<PaymentDto> getAllPayments() {
        return paymentRepository.findAllWithParticipant().stream()
                .map(p -> toDto(p, p.getParticipant()))
                .collect(Collectors.toList());
    }

    private PaymentDto toDto(Payment payment, Participant participant) {
        return new PaymentDto(
                payment.getId(),
                participant.getId(),
                participant.getName(),
                participant.getPhone(),
                payment.getMonthNumber(),
                payment.isPaid()
        );
    }
}
