package com.app.chitty.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chitty")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chitty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "monthly_amount")
    private Double monthlyAmount;

    @Column(name = "total_members")
    private Integer totalMembers;

    private Integer duration;

    @Column(name = "start_month")
    private Integer startMonth; // 1=Jan, 2=Feb, ..., 12=Dec
}
