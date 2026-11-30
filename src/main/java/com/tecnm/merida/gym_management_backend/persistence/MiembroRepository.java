package com.tecnm.merida.gym_management_backend.persistence;

import com.tecnm.merida.gym_management_backend.domain.Member;
import com.tecnm.merida.gym_management_backend.domain.repository.MemberRepository;
import com.tecnm.merida.gym_management_backend.persistence.crud.MiembroCrudRepository;
import com.tecnm.merida.gym_management_backend.persistence.entity.Miembro;
import com.tecnm.merida.gym_management_backend.persistence.mapper.MemberMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MiembroRepository implements MemberRepository {

    @Autowired
    private MiembroCrudRepository miembroCrudRepository;

    @Autowired
    private MemberMapper mapper;

    @Override
    public List<Member> getAll() {
        return mapper.toMembers((List<Miembro>) miembroCrudRepository.findAll());
    }

    @Override
    public Optional<Member> getMember(Integer memberId) {
        return miembroCrudRepository.findById(memberId).map(mapper::toMember);
    }

    @Override
    public Member save(Member member) {
        Miembro miembro = mapper.toMiembro(member);
            if (miembro.getContrasena() == null && miembro.getIdMiembro() != null) {
            miembroCrudRepository.findById(miembro.getIdMiembro())
                    .ifPresent(existing -> miembro.setContrasena(existing.getContrasena()));
        }
        return mapper.toMember(miembroCrudRepository.save(miembro));
    }

    @Override
    public void delete(Integer memberId) {
        miembroCrudRepository.deleteById(memberId);
    }
}