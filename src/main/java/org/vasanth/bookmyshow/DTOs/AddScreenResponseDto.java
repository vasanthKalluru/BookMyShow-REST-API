package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Screen;

@Getter
@Setter
public class AddScreenResponseDto {
    private ResponseStatus responseStatus;
    private String message;
    private Screen screen;
}
