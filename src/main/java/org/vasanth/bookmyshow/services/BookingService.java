package org.vasanth.bookmyshow.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.vasanth.bookmyshow.Exceptions.OneOrMoreSeatsAlreadyReservedException;
import org.vasanth.bookmyshow.Exceptions.ShowNotFoundException;
import org.vasanth.bookmyshow.Exceptions.UserNotFoundException;
import org.vasanth.bookmyshow.Repositories.*;
import org.vasanth.bookmyshow.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired private BookingRepository bookingRepository;
    @Autowired private MovieRepository movieRepository;
    @Autowired private PaymentRepository paymentRepository;
    @Autowired private RegionRepository regionRepository;
    @Autowired private ScreenRepository screenRepository;
    @Autowired private SeatTypeRepository seatTypeRepository;
    @Autowired private SeatRepository seatRepository;
    @Autowired private ShowSeatRepository showSeatRepository;
    @Autowired private TheaterRepository theaterRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ShowRepository showRepository;
    @Autowired private StringRedisTemplate stringRedisTemplate;

    public List<Movie> getMovies() {
            return movieRepository.findAll();
    }

    public List<Show> getShows(String movieSelected) {
        return showRepository.findAllByMovie_name(movieSelected);
    }

    public Booking reserveBooking(Long userId, Long showId, List<Long> selectedShowSeatIds) {
        Optional<User> userOptional = userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException("The user with given id is not found");
        }
        Optional<Show> showOptional = showRepository.findById(showId);
        if(showOptional.isEmpty())
            throw new ShowNotFoundException("The show with given id does not exist");

        List<String> successfulKeys = new ArrayList<>();
        boolean isSuccess = true;
        for (Long selectedShowSeatId : selectedShowSeatIds) {
            String key = "show" + showId + "seat" + selectedShowSeatId;

            // setIfAbsent returns Boolean (true if set, false if already exists)
            Boolean result = stringRedisTemplate.opsForValue().setIfAbsent(key, "RESERVED");

            // Use Boolean.TRUE.equals to safely handle potential null returns from Redis
            if (Boolean.TRUE.equals(result)) {
                successfulKeys.add(key);
            } else {
                isSuccess = false;
                break; // Stop processing further seats if one fails
            }
        }

        if(!isSuccess){
            for (String successfulKey : successfulKeys) {
                stringRedisTemplate.delete(successfulKey);
            }
            throw new OneOrMoreSeatsAlreadyReservedException("One or more seats are already taken. please try again.");
        }

        Booking booking = new Booking();

        List<ShowSeat> showSeats = showSeatRepository.findAllById(selectedShowSeatIds);
        showSeats = showSeats.stream().map(showSeat -> {showSeat.setSeatStatus(SeatStatus.LOCKED);
            return showSeatRepository.save(showSeat);
            }).collect(Collectors.toList());
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setUser(userOptional.get());
        booking.setShowSeatList(showSeats);
        booking.setTotalAmount(selectedShowSeatIds.size()*100);

        return bookingRepository.save(booking);

    }
}
