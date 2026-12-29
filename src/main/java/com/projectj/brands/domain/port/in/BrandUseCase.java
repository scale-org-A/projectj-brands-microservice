package com.projectj.brands.domain.port.in;

import com.projectj.brands.domain.model.Brand;
import com.projectj.brands.domain.model.PageQuery;
import com.projectj.brands.domain.model.PageResult;

import java.util.List;

public interface BrandUseCase {
    Brand create(Brand brand);
    Brand update(Long id, Brand brand);
    void delete(Long id);
    Brand getById(Long id);
    PageResult<Brand> getAll(PageQuery pageQuery);
    List<Brand> getAllActive();
    List<Brand> getAllByIds(List<Long> ids);
    Brand updateStatus(Long id, Brand.BrandStatus status);
}
