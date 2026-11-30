package com.tecnm.merida.gym_management_backend.persistence.crud;

import com.tecnm.merida.gym_management_backend.persistence.entity.Miembro;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface MiembroCrudRepository extends CrudRepository<Miembro, Integer> {

    Optional<Miembro> findByCorreoElectronico(String correoElectronico);
}