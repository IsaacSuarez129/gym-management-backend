package com.tecnm.merida.gym_management_backend.domain.repository;

import com.tecnm.merida.gym_management_backend.domain.Plan;

import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    List<Plan> getAll();
    Optional<Plan> getPlan(Integer planId);
    Plan save(Plan plan);
    void delete(Integer planId);
}