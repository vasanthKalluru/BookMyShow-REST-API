package org.vasanth.bookmyshow.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.vasanth.bookmyshow.Exceptions.*;
import org.vasanth.bookmyshow.Repositories.*;
import org.vasanth.bookmyshow.models.*;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AdminServices {
    @Autowired private BookingRepository bookingRepository;
    @Autowired private MovieRepository movieRepository;
    @Autowired private PaymentRepository paymentRepository;
    @Autowired private RegionRepository regionRepository;
    @Autowired private  ScreenRepository screenRepository;
    @Autowired private SeatTypeRepository seatTypeRepository;
    @Autowired private SeatRepository seatRepository;
    @Autowired private ShowSeatRepository showSeatRepository;
    @Autowired private TheaterRepository theaterRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ShowRepository showRepository;

    public Region addRegion(String region_name){
        Optional<Region> regionOptional = regionRepository.findByName(region_name);
        if(!regionOptional.isEmpty())
            throw new RegionAlreadyExistsException("The region with the name: "+region_name+ " already exists");
        Region region = new Region();
        region.setName(region_name);
        return regionRepository.save(region);
    }

    public Theater addTheater(String name, String region_name){
        Optional<Region> regionOptional = regionRepository.findByName(region_name);
        if(regionOptional.isEmpty())
                throw new RegionNotFoundException("The region requested does not exists");

        Optional<Theater> theaterOptional = theaterRepository.findByNameAndRegion_Name(name,region_name);

        if(!theaterOptional.isEmpty())
            throw new TheaterAlreadyExistsException("The theater: "+name+" already exists in this region: "+region_name);


        Theater theater = new Theater();
        theater.setName(name);
        theater.setRegion(regionOptional.get());
        theater = theaterRepository.save(theater);
        return theater;
    }

    public Screen addScreen(String name, String theater_name){
        Optional<Theater> theaterOptional = theaterRepository.findByName(theater_name);

        if(theaterOptional.isEmpty())
                throw new TheaterNotFoundException("This theater is not found in the database.");

        Optional<Screen> screenOptional = screenRepository.findByNameAndTheater_name(name,theater_name);
        if(screenOptional.isPresent())
            throw new ScreenAlreadyExistsException("The screen : "+name+" already exists in the theater: "+theater_name);


        Theater theater = theaterOptional.get();
        Screen screen = new Screen();
        screen.setName(name);
        screen.setTheater(theater);
        screen.setFeaturesList(List.of(ScreenFeatures.TWO_D,ScreenFeatures.THREE_D,ScreenFeatures.DOLBY_ATMOS));
        return screenRepository.save(screen);
    }

    public Seat addSeat(int number,String seatTypeName, String screenName, String theaterName, int row, int col){
        Optional<Screen> screenOptional  = screenRepository.findByNameAndTheater_name(screenName,theaterName);
        Optional<SeatType> seatTypeOptional = seatTypeRepository.findByName(seatTypeName);

        if(screenOptional.isEmpty())
            throw new ScreenNotFoundException("No screen with screen name : "+screenName+" is found in the theater: "+theaterName);

        SeatType seatType;
        if(seatTypeOptional.isEmpty()){
            seatType = new SeatType();
            seatType.setName(seatTypeName);
            seatType = seatTypeRepository.save(seatType);
        } else{
            seatType = seatTypeOptional.get();
        }

        Screen screen = screenOptional.get();

        List<Seat> seats = screen.getSeats();
        for(Seat existing_seat:seats){
            if(existing_seat.getNumber()==number)
                throw new SeatAlreadyExistsException("The seat with number: "+number+" already exists in the screen");
        }

        Seat seat= new Seat();
        seat.setNumber(number);
        seat.setSeatType(seatType);
        seat.setRow(row);
        seat.setCol(col);


        seats.add(seat);
        screen.setSeats(seats);

        screenRepository.save(screen);

        return seat;
    }

    public Movie addMovie(String movieName, List<ScreenFeatures> movieReleaseFeatures){
        Optional<Movie> movieOptional = movieRepository.findByName(movieName);
        if(movieOptional.isPresent())
            throw new MovieAlreadyExistsException("The movie "+movieName+" already exists in the database");
        Movie movie= new Movie();
        movie.setName(movieName);
        movie.setScreenFeaturesList(movieReleaseFeatures);
        return movieRepository.save(movie);
    }

    public Show addShow(String movieName, Date startTime, Date endTime, String theaterName, String ScreenName){
        Optional<Movie> movieOptional = movieRepository.findByName(movieName);
        Optional<Screen> screenOptional = screenRepository.findByNameAndTheater_name(ScreenName,theaterName);
        Optional<Theater> theaterOptional = theaterRepository.findByName(theaterName);
        if(movieOptional.isEmpty())
            throw new MovieNotFoundException("The movie : "+movieName +" is not found in the movies list");
        if(screenOptional.isEmpty())
            throw new ScreenNotFoundException("The screen "+ScreenName+" is not found in the theater: "+theaterName);
        Optional<Show> showOptional =
                showRepository.findByMovie_name_AndScreen_name_AndTheater_name_AndStartTime_AndEndTime(
                        movieName, ScreenName, theaterName,startTime,endTime);

        if(showOptional.isPresent())
                throw new ShowAlreadyExistsException("The show already exists");

        Show show = new Show();
        show.setTheater(theaterOptional.get());
        show.setScreen(screenOptional.get());
        show.setFeaturesList(movieOptional.get().getScreenFeaturesList());
        show.setStartTime(startTime);
        show.setEndTime(endTime);
        show.setMovie(movieOptional.get());

        List<Seat> seats = screenOptional.get().getSeats();
        List<ShowSeat> showSeats = new ArrayList<>();
        seats.forEach(seat -> {
            ShowSeat showSeat = new ShowSeat();
            showSeat.setShow(show);
            showSeat.setSeat(seat);
            showSeat.setSeatStatus(SeatStatus.AVAILABLE);
            showSeat.setPrice(100.00);
            showSeats.add(showSeat);
        });

        show.setShowSeats(showSeats);

        return showRepository.save(show);

    }

    public User addUser(String name, String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent())
            throw new UserAlreadyExistsException("The user already exists with the email id: "+email);

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encoded_password = passwordEncoder.encode(password);
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(encoded_password);
        return userRepository.save(user);
    }
}
