package com.projectj.brands.domain.model;

public record PageQuery(
    int pageNumber,
    int pageSize,
    String sortBy,
    SortDirection direction
) {
    public enum SortDirection {
        ASC, DESC
    }

    public PageQuery {
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number must be >= 0");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        if (sortBy == null || sortBy.isBlank()) {
            sortBy = "id";
        }
        if (direction == null) {
            direction = SortDirection.ASC;
        }
    }

    public static PageQuery of(int page, int size) {
        return new PageQuery(page, size, "id", SortDirection.ASC);
    }

    public static PageQuery of(int page, int size, String sortBy) {
        return new PageQuery(page, size, sortBy, SortDirection.ASC);
    }

    public static PageQuery of(int page, int size, String sortBy, String direction) {
        SortDirection sortDirection = "DESC".equalsIgnoreCase(direction)
            ? SortDirection.DESC
            : SortDirection.ASC;
        return new PageQuery(page, size, sortBy, sortDirection);
    }
}
