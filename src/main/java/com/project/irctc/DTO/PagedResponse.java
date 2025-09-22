package com.project.irctc.DTO;

import org.springframework.data.domain.Page;

import java.util.List;

public record PagedResponse<T>(int page,
                               int size,
                               int totalElements,
                               List<T> content,
                               boolean first,
                               boolean last)
{
    public static <T> PagedResponse<T> fromPage(Page<T> page){
            return  new PagedResponse<>(
                    page.getNumber(),
                    page.getTotalPages(),
                    page.getSize(),
                    page.getContent(),
                    page.isFirst(),
                    page.isLast()
            );
            }
}
