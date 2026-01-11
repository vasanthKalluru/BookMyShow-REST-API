package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Theater;

@Getter
@Setter
public class AddTheaterResponseDto {
    private ResponseStatus responseStatus;
    private Theater theater;
    private String message;
}
