package org.vasanth.bookmyshow.controllers;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.vasanth.bookmyshow.DTOs.ReserveBookingRequestDto;
import org.vasanth.bookmyshow.DTOs.ReserveBookingResponseDto;
import org.vasanth.bookmyshow.DTOs.ResponseStatus;
import org.vasanth.bookmyshow.models.Booking;
import org.vasanth.bookmyshow.models.Movie;
import org.vasanth.bookmyshow.models.Show;
import org.vasanth.bookmyshow.services.BookingService;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @Autowired private BookingService bookingService;

    @GetMapping("/movies")
    public List<Movie> getMovies(){
        return bookingService.getMovies();
    }

    @GetMapping("/shows/{movieName}")
    @Transactional
    public List<Show> getShows(@PathVariable("movieName") String movieSelected) {
        return bookingService.getShows(movieSelected);
    }

    @PostMapping("/reserve")
    public ReserveBookingResponseDto reserveBooking(@RequestBody ReserveBookingRequestDto requestDto){
        Long userId = requestDto.getUserId();
        Long showId = requestDto.getShowId();
        List<Long> selectedShowSeatIds = requestDto.getSelectedSeatIds();

        ReserveBookingResponseDto responseDto = new ReserveBookingResponseDto();
        try{
            Booking booking = bookingService.reserveBooking(userId,showId,selectedShowSeatIds);
            responseDto.setBooking(booking);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
            responseDto.setMessage("Hurrah the booking is successful. Enjoy your movie");
        } catch(Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }
}
