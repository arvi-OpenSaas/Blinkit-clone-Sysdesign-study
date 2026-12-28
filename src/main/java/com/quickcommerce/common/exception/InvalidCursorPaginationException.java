package com.quickcommerce.common.exception;

public class InvalidCursorPaginationException extends RuntimeException {

    public InvalidCursorPaginationException(Long cursor, int size){
        super("Invalid pagination: cursor = "+ cursor + ",size= " + size +" Cursor must be non-negative, non null and size must be positive.");
    }
}
