package com.projectj.brands.api.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record BrandResponse(
        Long id,
        String name,
        String description,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
