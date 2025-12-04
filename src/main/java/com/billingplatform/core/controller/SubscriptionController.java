package com.billingplatform.core.controller;

import com.billingplatform.core.dto.CreateSubscriptionRequest;
import com.billingplatform.core.dto.SubscriptionResponse;
import com.billingplatform.core.entity.Subscription;
import com.billingplatform.core.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SubscriptionController {
    private final SubscriptionService subscriptionService; // <-- interface now

    @PostMapping("/subscriptions")
    public ResponseEntity<Subscription> create(@RequestBody @Validated CreateSubscriptionRequest req) {
        Subscription s = subscriptionService.createSubscription(req);
        return ResponseEntity.status(201).body(s);
    }

    @GetMapping("/subscriptions/{id}")
    public ResponseEntity<SubscriptionResponse> get(@PathVariable Long id) {
        SubscriptionResponse resp = subscriptionService.getSubscriptionResponse(id);
        return ResponseEntity.ok(resp);
    }
}
