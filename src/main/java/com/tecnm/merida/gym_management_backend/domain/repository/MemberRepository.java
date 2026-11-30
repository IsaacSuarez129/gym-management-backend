package com.tecnm.merida.gym_management_backend.domain.repository;

import com.tecnm.merida.gym_management_backend.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    List<Member> getAll();
    Optional<Member> getMember(Integer memberId);
    Member save(Member member);
    void delete(Integer memberId);
}