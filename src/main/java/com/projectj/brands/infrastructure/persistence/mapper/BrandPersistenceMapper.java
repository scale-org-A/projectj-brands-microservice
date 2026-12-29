package com.projectj.brands.infrastructure.persistence.mapper;

import com.projectj.brands.domain.model.Brand;
import com.projectj.brands.domain.model.Brand.BrandStatus;
import com.projectj.brands.infrastructure.persistence.entity.BrandJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface BrandPersistenceMapper {

    @Mapping(target = "status", source = "status", qualifiedByName = "intToStatus")
    Brand toDomain(BrandJpaEntity entity);

    @Mapping(target = "status", source = "status", qualifiedByName = "statusToInt")
    BrandJpaEntity toEntity(Brand domain);

    @Named("intToStatus")
    default BrandStatus intToStatus(Integer value) {
        return BrandStatus.fromValue(value);
    }

    @Named("statusToInt")
    default Integer statusToInt(BrandStatus status) {
        return status != null ? status.getValue() : null;
    }
}
