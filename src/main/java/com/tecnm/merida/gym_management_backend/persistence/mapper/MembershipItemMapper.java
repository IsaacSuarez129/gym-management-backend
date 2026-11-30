package com.tecnm.merida.gym_management_backend.persistence.mapper;

import com.tecnm.merida.gym_management_backend.domain.MembershipItem;
import com.tecnm.merida.gym_management_backend.persistence.entity.MembresiaDetalle;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface MembershipItemMapper {

    @Mappings({
            @Mapping(source = "idPlan", target = "planId"),
            @Mapping(source = "cantidad", target = "quantity"),
            @Mapping(source = "estado", target = "active")
    })
    MembershipItem toMembershipItem(MembresiaDetalle detalle);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "id", ignore = true)
    })
    MembresiaDetalle toMembresiaDetalle(MembershipItem item);
}