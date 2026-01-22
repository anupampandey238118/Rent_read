package com.crio.rent_read.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) { super(message); }
}