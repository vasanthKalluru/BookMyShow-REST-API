package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.Movie;
import org.vasanth.bookmyshow.models.ScreenFeatures;

import java.util.List;

@Getter
@Setter
public class AddMovieResponseDto {
    private Movie movie;
    private ResponseStatus responseStatus;
    private String message;
}
