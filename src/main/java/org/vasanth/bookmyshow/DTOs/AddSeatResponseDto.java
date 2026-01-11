package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Seat;

@Getter
@Setter
public class AddSeatResponseDto {
    private Seat seat;
    private ResponseStatus responseStatus;
    private String message;
}
