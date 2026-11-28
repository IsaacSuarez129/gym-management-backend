package com.tecnm.merida.gym_management_backend.service;

import com.tecnm.merida.gym_management_backend.entity.Plan;
import com.tecnm.merida.gym_management_backend.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    @Autowired
    private PlanRepository planRepository;

    public List<Plan> getAll() {
        return (List<Plan>) planRepository.findAll();
    }

    public Optional<Plan> getPlan(Integer id) {
        return planRepository.findById(id);
    }

    public Plan save(Plan plan) {
        validate(plan);
        plan.setId(null);
        if (plan.getActive() == null) {
            plan.setActive(true);
        }
        return planRepository.save(plan);
    }

    public Optional<Plan> update(Integer id, Plan plan) {
        return getPlan(id).map(existingPlan -> {
            validate(plan);
            plan.setId(id);
            if (plan.getActive() == null) {
                plan.setActive(existingPlan.getActive());
            }
            return planRepository.save(plan);
        });
    }

    public boolean delete(Integer id) {
        if (getPlan(id).isPresent()) {
            planRepository.deleteById(id);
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