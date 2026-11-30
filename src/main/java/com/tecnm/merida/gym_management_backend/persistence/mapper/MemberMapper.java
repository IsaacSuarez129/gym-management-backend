package com.tecnm.merida.gym_management_backend.persistence.mapper;

import com.tecnm.merida.gym_management_backend.domain.Member;
import com.tecnm.merida.gym_management_backend.persistence.entity.Miembro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    @Mappings({
            @Mapping(source = "idMiembro", target = "memberId"),
            @Mapping(source = "nombre", target = "firstName"),
            @Mapping(source = "apellidos", target = "lastName"),
            @Mapping(source = "celular", target = "cellPhone"),
            @Mapping(source = "correoElectronico", target = "email"),
            @Mapping(target = "password", ignore = true),
            @Mapping(source = "estado", target = "active")
    })
    Member toMember(Miembro miembro);

    List<Member> toMembers(List<Miembro> miembros);

    @Mappings({
            @Mapping(source = "memberId", target = "idMiembro"),
            @Mapping(source = "firstName", target = "nombre"),
            @Mapping(source = "lastName", target = "apellidos"),
            @Mapping(source = "cellPhone", target = "celular"),
            @Mapping(source = "email", target = "correoElectronico"),
            @Mapping(source = "password", target = "contrasena"),
            @Mapping(source = "active", target = "estado")
    })
    Miembro toMiembro(Member member);
}