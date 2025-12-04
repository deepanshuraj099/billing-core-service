package com.billingplatform.core.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "core_product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;
}
