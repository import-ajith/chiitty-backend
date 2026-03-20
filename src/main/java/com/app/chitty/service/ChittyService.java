package com.app.chitty.service;

import com.app.chitty.dto.ChittyRequest;
import com.app.chitty.entity.Chitty;
import com.app.chitty.repository.ChittyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChittyService {

    private final ChittyRepository chittyRepository;

    public Chitty getChittyDetails() {
        return chittyRepository.findAll().stream().findFirst()
                .orElse(null); // Or return a default empty object
    }

    @Transactional
    public Chitty saveOrUpdateChitty(ChittyRequest request) {
        Chitty chitty = chittyRepository.findAll().stream().findFirst().orElse(new Chitty());
        chitty.setName(request.getName());
        chitty.setMonthlyAmount(request.getMonthlyAmount());
        chitty.setDuration(request.getDuration());
        chitty.setTotalMembers(request.getTotalMembers());
        chitty.setStartMonth(request.getStartMonth() != null ? request.getStartMonth() : 1);
        return chittyRepository.save(chitty);
    }
}
