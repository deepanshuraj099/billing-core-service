package com.billingplatform.core.service;

import com.billingplatform.core.dto.CreateSubscriptionRequest;
import com.billingplatform.core.dto.SubscriptionResponse;
import com.billingplatform.core.entity.Subscription;

public interface SubscriptionService {
    Subscription createSubscription(CreateSubscriptionRequest req);
    SubscriptionResponse getSubscriptionResponse(Long subscriptionId);
}
