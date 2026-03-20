package com.app.chitty.repository;

import com.app.chitty.entity.Draw;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DrawRepository extends JpaRepository<Draw, Long> {
    Optional<Draw> findByMonthNumber(Integer monthNumber);
}
