package com.quickcommerce.common.exception;

public class InvalidPaginationException extends RuntimeException{

    public InvalidPaginationException(int page, int size){
        super("Invalid pagination: page= "+ page + ",size= " + size +" Page must be non-negative and size must be positive.");
    }

}
