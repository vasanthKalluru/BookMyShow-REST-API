package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddSeatRequestDto {
    private int number;
    private String seatTypeName;
    private String screenName;
    private String theaterName;
    private int row;
    private int col;
}
