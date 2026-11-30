package com.tecnm.merida.gym_management_backend.persistence;

import com.tecnm.merida.gym_management_backend.domain.Membership;
import com.tecnm.merida.gym_management_backend.domain.repository.MembershipRepository;
import com.tecnm.merida.gym_management_backend.persistence.crud.MembresiaCrudRepository;
import com.tecnm.merida.gym_management_backend.persistence.entity.Membresia;
import com.tecnm.merida.gym_management_backend.persistence.mapper.MembershipMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MembresiaRepository implements MembershipRepository {

    @Autowired
    private MembresiaCrudRepository membresiaCrudRepository;

    @Autowired
    private MembershipMapper mapper;

    @Override
    public List<Membership> getAll() {
        return mapper.toMemberships((List<Membresia>) membresiaCrudRepository.findAll());
    }

    @Override
    public Optional<List<Membership>> getByMember(Integer memberId) {
        return membresiaCrudRepository.findByIdMiembro(memberId)
                .filter(membresias -> !membresias.isEmpty())
                .map(mapper::toMemberships);
    }

    @Override
    public Membership save(Membership membership) {
        return mapper.toMembership(membresiaCrudRepository.save(mapper.toMembresia(membership)));
    }
}