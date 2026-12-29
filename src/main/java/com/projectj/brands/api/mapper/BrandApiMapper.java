package com.projectj.brands.api.mapper;

import com.projectj.brands.api.dto.request.BrandRequest;
import com.projectj.brands.api.dto.request.UpdateBrandRequest;
import com.projectj.brands.api.dto.response.BrandResponse;
import com.projectj.brands.domain.model.Brand;
import com.projectj.brands.domain.model.Brand.BrandStatus;
import com.projectj.brands.domain.model.PageResult;
import com.projectj.brands.shared.response.PagedApiReturn;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BrandApiMapper {

    @Mapping(target = "status", source = "status", qualifiedByName = "statusToString")
    BrandResponse toResponse(Brand domain);

    List<BrandResponse> toResponseList(List<Brand> domainList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Brand toDomain(BrandRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", source = "status", qualifiedByName = "intToStatus")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Brand toDomain(UpdateBrandRequest request);

    // ── Conversiones que el Controller NO debe conocer ──

    default BrandStatus toStatus(Integer value) {
        return BrandStatus.fromValue(value);
    }

    default PagedApiReturn<BrandResponse> toPagedResponse(String message, PageResult<Brand> pageResult) {
        PageResult<BrandResponse> mappedResult = pageResult.map(this::toResponse);
        return PagedApiReturn.ok(message, mappedResult);
    }

    // ── Conversores internos ──

    @Named("statusToString")
    default String statusToString(BrandStatus status) {
        return status != null ? status.name() : null;
    }

    @Named("intToStatus")
    default BrandStatus intToStatus(Integer value) {
        return BrandStatus.fromValue(value);
    }
}
