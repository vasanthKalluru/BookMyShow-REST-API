package org.vasanth.bookmyshow.Exceptions;

public class ShowAlreadyExistsException extends RuntimeException {
    public ShowAlreadyExistsException(String theShowAlreadyExists) {
        super(theShowAlreadyExists);
    }
}
