package com.tecnm.merida.gym_management_backend.domain.service;

import com.tecnm.merida.gym_management_backend.domain.Plan;
import com.tecnm.merida.gym_management_backend.domain.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    @Autowired
    private PlanRepository planRepository;

    public List<Plan> getAll() {
        return planRepository.getAll();
    }

    public Optional<Plan> getPlan(Integer planId) {
        return planRepository.getPlan(planId);
    }

    public Plan save(Plan plan) {
        validate(plan);
        plan.setPlanId(null);
        if (plan.getActive() == null) {
            plan.setActive(true);
        }
        return planRepository.save(plan);
    }

    public Optional<Plan> update(Integer planId, Plan plan) {
        return getPlan(planId).map(existingPlan -> {
            validate(plan);
            plan.setPlanId(planId);
            if (plan.getActive() == null) {
                plan.setActive(existingPlan.getActive());
            }
            return planRepository.save(plan);
        });
    }

    public boolean delete(Integer planId) {
        if (getPlan(planId).isPresent()) {
            planRepository.delete(planId);
            return true;
        } else {
            return false;
        }
    }

    private void validate(Plan plan) {
        if (plan.getName() == null || plan.getName().isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (plan.getPrice() == null || plan.getPrice() < 0) {
            throw new IllegalArgumentException("price is required and must be zero or greater");
        }
        if (plan.getDurationDays() == null || plan.getDurationDays() <= 0) {
            throw new IllegalArgumentException("durationDays is required and must be greater than zero");
        }
    }
}