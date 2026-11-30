package com.tecnm.merida.gym_management_backend.persistence;

import com.tecnm.merida.gym_management_backend.domain.Plan;
import com.tecnm.merida.gym_management_backend.domain.repository.PlanRepository;
import com.tecnm.merida.gym_management_backend.persistence.crud.PlanGimnasioCrudRepository;
import com.tecnm.merida.gym_management_backend.persistence.entity.PlanGimnasio;
import com.tecnm.merida.gym_management_backend.persistence.mapper.PlanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PlanGimnasioRepository implements PlanRepository {

    @Autowired
    private PlanGimnasioCrudRepository planGimnasioCrudRepository;

    @Autowired
    private PlanMapper mapper;

    @Override
    public List<Plan> getAll() {
        return mapper.toPlans((List<PlanGimnasio>) planGimnasioCrudRepository.findAll());
    }

    @Override
    public Optional<Plan> getPlan(Integer planId) {
        return planGimnasioCrudRepository.findById(planId).map(mapper::toPlan);
    }

    @Override
    public Plan save(Plan plan) {
        return mapper.toPlan(planGimnasioCrudRepository.save(mapper.toPlanGimnasio(plan)));
    }

    @Override
    public void delete(Integer planId) {
        planGimnasioCrudRepository.deleteById(planId);
    }
}