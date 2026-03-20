package com.app.chitty.repository;

import com.app.chitty.entity.Participant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    Optional<Participant> findByToken(String token);
    List<Participant> findByHasWonFalse();
    List<Participant> findByHasWonTrue();

    @Query("SELECT p FROM Participant p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :term, '%')) OR p.phone LIKE CONCAT('%', :term, '%')")
    Page<Participant> searchByNameOrPhone(@Param("term") String term, Pageable pageable);
}

