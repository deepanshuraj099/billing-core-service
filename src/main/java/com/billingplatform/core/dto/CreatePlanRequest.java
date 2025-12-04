package com.billingplatform.core.dto;

import com.billingplatform.core.entity.PlanType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreatePlanRequest {
    @NotBlank
    private String planKey;

    @NotBlank
    private String productName;

    @NotNull
    private PlanType type;

    private BigDecimal flatFee;
    private BigDecimal pricePerUnit;
    private Long freeUnits = 0L;
}
