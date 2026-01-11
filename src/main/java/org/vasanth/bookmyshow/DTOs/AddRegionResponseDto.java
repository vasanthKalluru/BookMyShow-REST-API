package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Region;

@Getter
@Setter
public class AddRegionResponseDto {
    private Region region;
    private ResponseStatus responseStatus;
    private String message;
}
