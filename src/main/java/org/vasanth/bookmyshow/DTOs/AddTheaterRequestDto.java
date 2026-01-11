package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTheaterRequestDto {
    private String theater_name;
    private String region_name;
}
