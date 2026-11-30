package com.tecnm.merida.gym_management_backend.persistence.crud;

import com.tecnm.merida.gym_management_backend.persistence.entity.Membresia;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MembresiaCrudRepository extends CrudRepository<Membresia, Integer> {

    Optional<List<Membresia>> findByIdMiembro(Integer idMiembro);
}