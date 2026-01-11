package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.ScreenFeatures;

import java.util.List;

@Getter
@Setter
public class AddMovieRequestDto {
    private String movieName;
    private List<ScreenFeatures> movieFeatures;
}
