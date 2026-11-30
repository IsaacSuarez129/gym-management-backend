package com.tecnm.merida.gym_management_backend.domain.repository;

import com.tecnm.merida.gym_management_backend.domain.Membership;

import java.util.List;
import java.util.Optional;

public interface MembershipRepository {

    List<Membership> getAll();
    Optional<List<Membership>> getByMember(Integer memberId);
    Membership save(Membership membership);
}