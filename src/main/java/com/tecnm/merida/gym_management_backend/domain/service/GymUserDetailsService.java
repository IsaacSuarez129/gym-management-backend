package com.tecnm.merida.gym_management_backend.domain.service;

import com.tecnm.merida.gym_management_backend.persistence.crud.MiembroCrudRepository;
import com.tecnm.merida.gym_management_backend.persistence.entity.Miembro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class GymUserDetailsService implements UserDetailsService {

    @Autowired
    private MiembroCrudRepository miembroCrudRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Miembro miembro = miembroCrudRepository.findByCorreoElectronico(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new User(miembro.getCorreoElectronico(), miembro.getContrasena(), new ArrayList<>());
    }
}