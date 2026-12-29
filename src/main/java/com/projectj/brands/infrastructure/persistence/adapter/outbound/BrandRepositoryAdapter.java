package com.projectj.brands.infrastructure.persistence.adapter.outbound;

import com.projectj.brands.domain.model.Brand;
import com.projectj.brands.domain.model.PageQuery;
import com.projectj.brands.domain.model.PageResult;
import com.projectj.brands.domain.port.out.BrandRepositoryPort;
import com.projectj.brands.infrastructure.persistence.mapper.BrandPersistenceMapper;
import com.projectj.brands.infrastructure.persistence.repository.SpringDataBrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BrandRepositoryAdapter implements BrandRepositoryPort {

    private final SpringDataBrandRepository repository;
    private final BrandPersistenceMapper mapper;

    @Override
    public PageResult<Brand> findAll(PageQuery pageQuery) {
        Pageable pageable = toPageable(pageQuery);
        Page<Brand> page = repository.findAll(pageable).map(mapper::toDomain);
        return toPageResult(page);
    }
    
    private Pageable toPageable(PageQuery pageQuery) {
        Sort.Direction direction = pageQuery.direction() == PageQuery.SortDirection.DESC 
            ? Sort.Direction.DESC 
            : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, pageQuery.sortBy());
        return PageRequest.of(pageQuery.pageNumber(), pageQuery.pageSize(), sort);
    }
    
    private <T> PageResult<T> toPageResult(Page<T> page) {
        return PageResult.of(
            page.getContent(),
            page.getTotalElements(),
            page.getNumber(),
            page.getSize()
        );
    }

    @Override
    public List<Brand> findAllActive() {
        return repository.findAllActive().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Brand> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Brand> findAllById(List<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Brand save(Brand brand) {
        return mapper.toDomain(repository.save(mapper.toEntity(brand)));
    }

    @Override
    public void softDelete(Long id) {
        repository.softDeleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, Long id) {
        return repository.existsByNameAndIdNot(name, id);
    }
}
