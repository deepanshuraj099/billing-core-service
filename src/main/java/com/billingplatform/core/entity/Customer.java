package com.billingplatform.core.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "core_customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
}
