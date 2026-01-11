package org.vasanth.bookmyshow.Repositories;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class AddShowRequestDto {
    private String movieName;
    private Date startTime;
    private Date endTime;
    private String theaterName;
    private String ScreenName;
}
