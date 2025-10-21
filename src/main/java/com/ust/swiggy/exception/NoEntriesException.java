package com.ust.swiggy.exception;

public class NoEntriesException extends Exception{
    private static final long serialVersionUID = 1L;

    public NoEntriesException() {
        super();

    }

    public NoEntriesException(String message) {
        super(message);

    }

    public NoEntriesException(Throwable cause) {
        super(cause);

    }
}
