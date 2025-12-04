package com.billingplatform.core.service;

import com.billingplatform.core.dto.CreatePlanRequest;
import com.billingplatform.core.entity.Plan;

public interface PlanService {
    Plan createPlan(CreatePlanRequest req);
    Plan getPlan(Long id);
}
