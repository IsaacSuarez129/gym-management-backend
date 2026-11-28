package com.tecnm.merida.gym_management_backend.repository;

import com.tecnm.merida.gym_management_backend.entity.Member;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface MemberRepository extends CrudRepository<Member, Integer> {

    Optional<Member> findByEmail(String email);
}