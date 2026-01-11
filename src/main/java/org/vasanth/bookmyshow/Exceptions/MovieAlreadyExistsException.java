package org.vasanth.bookmyshow.Exceptions;

public class MovieAlreadyExistsException extends RuntimeException {
    public MovieAlreadyExistsException(String s) {
        super(s);
    }
}
