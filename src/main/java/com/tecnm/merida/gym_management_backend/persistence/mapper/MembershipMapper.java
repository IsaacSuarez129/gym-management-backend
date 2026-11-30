package com.tecnm.merida.gym_management_backend.persistence.mapper;

import com.tecnm.merida.gym_management_backend.domain.Membership;
import com.tecnm.merida.gym_management_backend.persistence.entity.Membresia;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring", uses = {MembershipItemMapper.class})
public interface MembershipMapper {

    @Mappings({
            @Mapping(source = "idMembresia", target = "membershipId"),
            @Mapping(source = "idMiembro", target = "memberId"),
            @Mapping(source = "fechaInicio", target = "startDate"),
            @Mapping(source = "fechaFin", target = "endDate"),
            @Mapping(source = "medioPago", target = "paymentMethod"),
            @Mapping(source = "notas", target = "notes"),
            @Mapping(source = "estado", target = "status"),
            @Mapping(source = "detalles", target = "items")
    })
    Membership toMembership(Membresia membresia);

    List<Membership> toMemberships(List<Membresia> membresias);

    @InheritInverseConfiguration
    Membresia toMembresia(Membership membership);
}