package com.quickcommerce.common.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import org.springframework.data.domain.Slice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@JsonPropertyOrder
@Getter
public class PaginatedResponse<T> {

    private final List<T> content;
    private final int page;
    private final int size;
    private final int numberOfElements;
    private final boolean hasNext;
    private final boolean hasPrevious;

    public PaginatedResponse(List<T> content, int page, int size, int numberOfElements, boolean hasNext, boolean hasPrevious) {
        this.content = List.copyOf(content);
        this.page = page;
        this.size = size;
        this.numberOfElements = numberOfElements;
        this.hasNext = hasNext;
        this.hasPrevious = hasPrevious;
    }

    public static <T> PaginatedResponse<T> from(Slice<T> slice) {

        return new PaginatedResponse<>(
                slice.getContent(),
                slice.getNumber(),
                slice.getSize(),
                slice.getNumberOfElements(),
                slice.hasNext(),
                slice.hasPrevious()
        );
    }
}
