package com.ust.swiggy.exception;

public class DuplicateErrorException extends Exception{
    private static final long serialVersionUID = 1L;

    public DuplicateErrorException() {
        super();

    }

    public DuplicateErrorException(String message) {
        super(message);

    }

    public DuplicateErrorException(Throwable cause) {
        super(cause);

    }
}
