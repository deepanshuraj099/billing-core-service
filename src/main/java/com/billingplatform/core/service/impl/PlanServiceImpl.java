package com.billingplatform.core.service.impl;

import com.billingplatform.core.dto.CreatePlanRequest;
import com.billingplatform.core.entity.Plan;
import com.billingplatform.core.entity.Product;
import com.billingplatform.core.exception.NotFoundException;
import com.billingplatform.core.repository.PlanRepository;
import com.billingplatform.core.repository.ProductRepository;
import com.billingplatform.core.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private ProductRepository productRepo;
    private PlanRepository planRepo;

    @Override
    @Transactional
    public Plan createPlan(CreatePlanRequest req) {
        Product product = productRepo.findByName(req.getProductName())
                .orElseGet(() -> productRepo.save(new Product(null, req.getProductName(), "")));

        Plan plan = new Plan();
        plan.setPlanKey(req.getPlanKey());
        plan.setProduct(product);
        plan.setType(req.getType());
        plan.setFlatFee(req.getFlatFee());
        plan.setPricePerUnit(req.getPricePerUnit());
        plan.setFreeUnits(req.getFreeUnits());

        return planRepo.save(plan);
    }

    @Override
    public Plan getPlan(Long id) {
        return planRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Plan not found"));
    }
}
