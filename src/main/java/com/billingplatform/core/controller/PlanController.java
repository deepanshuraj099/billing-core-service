package com.billingplatform.core.controller;

import com.billingplatform.core.dto.CreatePlanRequest;
import com.billingplatform.core.entity.Plan;
import com.billingplatform.core.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/plans")
@RequiredArgsConstructor
public class PlanController {
    private final PlanService planService; // <-- interface now

    @PostMapping
    public ResponseEntity<Plan> createPlan(@RequestBody @Validated CreatePlanRequest req) {
        Plan p = planService.createPlan(req);
        return ResponseEntity.status(201).body(p);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plan> getPlan(@PathVariable Long id) {
        return ResponseEntity.ok(planService.getPlan(id));
    }
}
