package com.tecnm.merida.gym_management_backend.repository;

import com.tecnm.merida.gym_management_backend.entity.Plan;
import org.springframework.data.repository.CrudRepository;

public interface PlanRepository extends CrudRepository<Plan, Integer> {
}