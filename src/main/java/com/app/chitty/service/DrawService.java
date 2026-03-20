package com.app.chitty.service;

import com.app.chitty.entity.Draw;
import com.app.chitty.entity.Participant;
import com.app.chitty.repository.DrawRepository;
import com.app.chitty.repository.ParticipantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class DrawService {
    
    private final DrawRepository drawRepository;
    private final ParticipantRepository participantRepository;

    @Transactional
    public Draw runDraw(Integer monthNumber) {
        if (drawRepository.findByMonthNumber(monthNumber).isPresent()) {
            throw new IllegalArgumentException("Draw for month " + monthNumber + " has already been conducted.");
        }

        List<Participant> eligibleParticipants = participantRepository.findByHasWonFalse();
        if (eligibleParticipants.isEmpty()) {
            throw new IllegalArgumentException("No eligible participants for the draw.");
        }

        int winnerIndex = new Random().nextInt(eligibleParticipants.size());
        Participant winner = eligibleParticipants.get(winnerIndex);

        winner.setHasWon(true);
        winner.setWinMonth(monthNumber);
        participantRepository.save(winner);

        Draw draw = new Draw();
        draw.setMonthNumber(monthNumber);
        draw.setWinner(winner);
        return drawRepository.save(draw);
    }

    public List<Draw> getDrawHistory() {
        return drawRepository.findAll();
    }
}
