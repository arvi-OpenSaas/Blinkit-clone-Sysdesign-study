package com.quickcommerce.common.dto;

import lombok.Getter;
import org.springframework.data.domain.Slice;

import java.util.List;
import java.util.function.Function;

@Getter
public class CursorPaginatedResponse<T> {

    private final List<T> content;
    private final int size;
    private final int numberOfElements;
    private final boolean hasNext;
    private final Long nextCursor;

    public CursorPaginatedResponse(List<T> content, int size, int numberOfElements, boolean hasNext, Long nextCursor){
        this.content = List.copyOf(content);
        this.size = size;
        this.numberOfElements = numberOfElements;
        this.hasNext = hasNext;
        this.nextCursor = nextCursor;
    }

    public static <T> CursorPaginatedResponse<T> from(Slice<T> slice, Function<T, Long> cursorExtractor) {

        Long nextCursor = null;

        if(slice.hasNext()){
            nextCursor = cursorExtractor.apply(slice.getContent().getLast());
        }

        return new CursorPaginatedResponse<>(
                slice.getContent(),
                slice.getSize(),
                slice.getNumberOfElements(),
                slice.hasNext(),
                nextCursor
        );
    }
}
