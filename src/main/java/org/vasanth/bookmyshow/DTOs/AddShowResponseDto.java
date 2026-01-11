package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Show;

@Getter
@Setter
public class AddShowResponseDto {
    private Show show;
    private ResponseStatus responseStatus;
    private String message;
}
