package com.tecnm.merida.gym_management_backend.repository;

import com.tecnm.merida.gym_management_backend.entity.Membership;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MembershipRepository extends CrudRepository<Membership, Integer> {

    Optional<List<Membership>> findByMemberId(Integer memberId);
}