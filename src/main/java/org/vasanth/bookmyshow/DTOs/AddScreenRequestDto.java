package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddScreenRequestDto {
    private String screen_name;
    private String Theater_name;
}
