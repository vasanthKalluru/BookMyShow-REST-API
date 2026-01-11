package org.vasanth.bookmyshow.Exceptions;

public class OneOrMoreSeatsAlreadyReservedException extends RuntimeException {
    public OneOrMoreSeatsAlreadyReservedException(String s) {
        super(s);
    }
}
