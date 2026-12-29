package com.projectj.brands.shared.response;

import com.projectj.brands.domain.model.PageResult;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagedApiReturn<T> {
    private boolean success;
    private String message;
    private List<T> data;
    private long totalElements;
    private int totalPages;
    private int page;
    private int size;

    public static <T> PagedApiReturn<T> ok(String message, PageResult<T> pageResult) {
        return new PagedApiReturn<>(
                true,
                message,
                pageResult.content(),
                pageResult.totalElements(),
                pageResult.totalPages(),
                pageResult.currentPage(),
                pageResult.pageSize()
        );
    }
}


