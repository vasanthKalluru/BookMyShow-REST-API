package org.vasanth.bookmyshow.Exceptions;

public class TheaterAlreadyExistsException extends RuntimeException {
    public TheaterAlreadyExistsException(String s) {
        super(s);
    }
}
