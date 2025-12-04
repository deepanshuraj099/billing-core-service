package com.billingplatform.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SubscriptionResponse {
    private Long subscriptionId;
    private String status;
    private LocalDate startDate;
    private PlanDto plan;
    private CustomerDto customer;
}
