package com.app.chitty.repository;

import com.app.chitty.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByParticipantId(Long participantId);
    Optional<Payment> findByParticipantIdAndMonthNumber(Long participantId, Integer monthNumber);
    List<Payment> findByMonthNumber(Integer monthNumber);

    @Query("SELECT p FROM Payment p JOIN FETCH p.participant")
    List<Payment> findAllWithParticipant();
}

