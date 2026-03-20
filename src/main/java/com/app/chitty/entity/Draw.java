package com.app.chitty.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "draws")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Draw {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "month_number", nullable = false)
    private Integer monthNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_participant_id", nullable = false)
    private Participant winner;
}
