package com.projectj.brands.api.controller;

import com.projectj.brands.api.dto.request.BrandRequest;
import com.projectj.brands.api.dto.request.UpdateBrandRequest;
import com.projectj.brands.api.dto.response.BrandResponse;
import com.projectj.brands.api.mapper.BrandApiMapper;
import com.projectj.brands.domain.model.PageQuery;
import com.projectj.brands.domain.port.in.BrandUseCase;
import com.projectj.brands.shared.response.ApiReturn;
import com.projectj.brands.shared.response.PagedApiReturn;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/brands")
@RequiredArgsConstructor
@Tag(name = "Brands", description = "Management of brands")
public class BrandController {

    private final BrandUseCase useCase;
    private final BrandApiMapper mapper;

    @PostMapping
    @Operation(summary = "Create a new brand")
    public ResponseEntity<ApiReturn<BrandResponse>> create(@Valid @RequestBody BrandRequest request) {
        BrandResponse response = mapper.toResponse(useCase.create(mapper.toDomain(request)));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiReturn.ok("Brand created successfully", response));
    }

    @GetMapping("/all")
    @Operation(summary = "List all active brands without pagination")
    public ResponseEntity<ApiReturn<List<BrandResponse>>> getAllActive() {
        List<BrandResponse> response = mapper.toResponseList(useCase.getAllActive());
        return ResponseEntity.ok(ApiReturn.ok("Brands retrieved successfully", response));
    }

    @GetMapping
    @Operation(summary = "List all brands")
    public ResponseEntity<PagedApiReturn<BrandResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        return ResponseEntity.ok(
                mapper.toPagedResponse(
                        "Brands retrieved successfully",
                        useCase.getAll(PageQuery.of(page, size, sortBy, direction))
                )
        );
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get brand by ID")
    public ResponseEntity<ApiReturn<BrandResponse>> getById(@PathVariable Long id) {
        BrandResponse response = mapper.toResponse(useCase.getById(id));
        return ResponseEntity.ok(ApiReturn.ok("Brand retrieved successfully", response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a brand")
    public ResponseEntity<ApiReturn<BrandResponse>> update(@PathVariable Long id,
            @Valid @RequestBody UpdateBrandRequest request) {
        BrandResponse response = mapper.toResponse(useCase.update(id, mapper.toDomain(request)));
        return ResponseEntity.ok(ApiReturn.ok("Brand updated successfully", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a brand")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update brand status")
    public ResponseEntity<ApiReturn<BrandResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam Integer status) {
        BrandResponse response = mapper.toResponse(useCase.updateStatus(id, mapper.toStatus(status)));
        return ResponseEntity.ok(ApiReturn.ok("Brand status updated successfully", response));
    }
}
