package com.projectj.brands.domain.model;

import java.util.List;
import java.util.function.Function;

public record PageResult<T>(
    List<T> content,
    long totalElements,
    int totalPages,
    int currentPage,
    int pageSize,
    boolean hasNext,
    boolean hasPrevious
) {
    public static <T> PageResult<T> of(
        List<T> content,
        long totalElements,
        int pageNumber,
        int pageSize
    ) {
        int totalPages = (int) Math.ceil((double) totalElements / pageSize);
        return new PageResult<>(
            content,
            totalElements,
            totalPages,
            pageNumber,
            pageSize,
            pageNumber < totalPages - 1,
            pageNumber > 0
        );
    }

    public <R> PageResult<R> map(Function<T, R> mapper) {
        return new PageResult<>(
            content.stream().map(mapper).toList(),
            totalElements,
            totalPages,
            currentPage,
            pageSize,
            hasNext,
            hasPrevious
        );
    }
}
