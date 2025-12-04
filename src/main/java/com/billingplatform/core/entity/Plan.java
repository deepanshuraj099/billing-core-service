package com.billingplatform.core.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "core_plan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String planKey;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Enumerated(EnumType.STRING)
    private PlanType type;

    private BigDecimal flatFee;

    private BigDecimal pricePerUnit;

    private Long freeUnits = 0L;
}
