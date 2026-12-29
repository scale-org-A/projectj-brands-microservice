package com.projectj.brands.application.service;

import com.projectj.brands.domain.port.in.BrandUseCase;
import com.projectj.brands.domain.model.Brand;
import com.projectj.brands.domain.model.PageQuery;
import com.projectj.brands.domain.model.PageResult;
import com.projectj.brands.domain.port.out.BrandRepositoryPort;
import com.projectj.brands.domain.exception.BrandException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService implements BrandUseCase {

    private final BrandRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Brand create(Brand brand) {
        if (repositoryPort.existsByName(brand.getName())) {
            throw BrandException.alreadyExists();
        }
        Brand newBrand = Brand.createNew(brand.getName(), brand.getDescription());
        return repositoryPort.save(newBrand);
    }

    @Override
    @Transactional
    public Brand update(Long id, Brand brand) {
        Brand existingBrand = repositoryPort.findById(id)
                .orElseThrow(BrandException::notFound);

        if (brand.getName() != null && !brand.getName().equals(existingBrand.getName())) {
            if (repositoryPort.existsByNameAndIdNot(brand.getName(), id)) {
                throw BrandException.alreadyExists();
            }
            existingBrand.changeName(brand.getName());
        }
        if (brand.getDescription() != null) {
            existingBrand.updateDescription(brand.getDescription());
        }
        if (brand.getStatus() != null) {
            existingBrand.changeStatus(brand.getStatus());
        }

        return repositoryPort.save(existingBrand);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repositoryPort.findById(id)
                .orElseThrow(BrandException::notFound);
        repositoryPort.softDelete(id);
    }

    @Override
    public Brand getById(Long id) {
        return repositoryPort.findById(id)
                .orElseThrow(BrandException::notFound);
    }

    @Override
    public PageResult<Brand> getAll(PageQuery pageQuery) {
        return repositoryPort.findAll(pageQuery);
    }

    @Override
    public List<Brand> getAllActive() {
        return repositoryPort.findAllActive();
    }

    @Override
    public List<Brand> getAllByIds(List<Long> ids) {
        return repositoryPort.findAllById(ids);
    }

    @Override
    @Transactional
    public Brand updateStatus(Long id, Brand.BrandStatus status) {
        Brand existingBrand = repositoryPort.findById(id)
                .orElseThrow(BrandException::notFound);
        existingBrand.changeStatus(status);
        return repositoryPort.save(existingBrand);
    }
}
