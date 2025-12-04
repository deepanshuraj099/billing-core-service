package com.billingplatform.core.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateSubscriptionRequest {
    @NotNull
    private Long customerId;
    @NotNull
    private Long planId;
}
