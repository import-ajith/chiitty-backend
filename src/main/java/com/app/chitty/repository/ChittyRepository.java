package com.app.chitty.repository;

import com.app.chitty.entity.Chitty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChittyRepository extends JpaRepository<Chitty, Long> {
}
