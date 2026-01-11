package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Booking;

@Getter
@Setter
public class ReserveBookingResponseDto {
    private Booking booking;
    private ResponseStatus responseStatus;
    private String message;

}
