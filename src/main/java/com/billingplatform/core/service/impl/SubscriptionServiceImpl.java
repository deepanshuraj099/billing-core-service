package com.billingplatform.core.service.impl;

import com.billingplatform.core.dto.CreateSubscriptionRequest;
import com.billingplatform.core.dto.CustomerDto;
import com.billingplatform.core.dto.PlanDto;
import com.billingplatform.core.dto.SubscriptionResponse;
import com.billingplatform.core.entity.Customer;
import com.billingplatform.core.entity.Plan;
import com.billingplatform.core.entity.Subscription;
import com.billingplatform.core.exception.NotFoundException;
import com.billingplatform.core.repository.CustomerRepository;
import com.billingplatform.core.repository.PlanRepository;
import com.billingplatform.core.repository.SubscriptionRepository;
import com.billingplatform.core.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepo;
    private final CustomerRepository customerRepo;
    private final PlanRepository planRepo;

    @Override
    @Transactional
    public Subscription createSubscription(CreateSubscriptionRequest req) {
        Customer customer = customerRepo.findById(req.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found"));
        Plan plan = planRepo.findById(req.getPlanId())
                .orElseThrow(() -> new NotFoundException("Plan not found"));

        Subscription s = new Subscription();
        s.setCustomer(customer);
        s.setPlan(plan);
        s.setStartDate(LocalDate.now());
        s.setStatus("ACTIVE");
        return subscriptionRepo.save(s);
    }

    @Override
    @Transactional(readOnly = true)
    public SubscriptionResponse getSubscriptionResponse(Long subscriptionId) {
        Subscription s = subscriptionRepo.findById(subscriptionId)
                .orElseThrow(() -> new NotFoundException("Subscription not found"));
        Plan p = s.getPlan();
        PlanDto planDto = new PlanDto(p.getPlanKey(), p.getType(), p.getPricePerUnit(), p.getFlatFee(), p.getFreeUnits());
        Customer c = s.getCustomer();
        CustomerDto customerDto = new CustomerDto(c.getId(), c.getName(), c.getEmail());
        return new SubscriptionResponse(s.getId(), s.getStatus(), s.getStartDate(), planDto, customerDto);
    }
}
