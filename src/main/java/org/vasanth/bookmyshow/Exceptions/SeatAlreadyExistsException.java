package org.vasanth.bookmyshow.Exceptions;

public class SeatAlreadyExistsException extends RuntimeException {
    public SeatAlreadyExistsException(String s) {
        super(s);
    }
}
