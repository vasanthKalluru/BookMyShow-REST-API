package org.vasanth.bookmyshow;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.vasanth.bookmyshow.DTOs.*;
import org.vasanth.bookmyshow.Repositories.AddShowRequestDto;
import org.vasanth.bookmyshow.controllers.AdminController;
import org.vasanth.bookmyshow.controllers.BookingController;
import org.vasanth.bookmyshow.controllers.UserController;
import org.vasanth.bookmyshow.models.Region;
import org.vasanth.bookmyshow.models.ScreenFeatures;
import org.vasanth.bookmyshow.models.SeatStatus;
import org.vasanth.bookmyshow.models.Show;

import java.util.*;

@Slf4j
@SpringBootApplication
public class BookMyShowApplication implements CommandLineRunner {
    @Autowired private AdminController adminController;
    @Autowired private BookingController bookingController;
    @Autowired private UserController userController;

    private Scanner scanner;


    public static void main(String[] args) {
        SpringApplication.run(BookMyShowApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception{
        // Create dummy data for testing the REST API
        createDummyData();
        
        // Comment out interactive booking for REST API mode
        // Uncomment the line below if you want console-based interaction
        // initateBooking();
        
        System.out.println("\n\n========================================");
        System.out.println("BookMyShow REST API Server Started!");
        System.out.println("========================================");
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println("\nAvailable Endpoints:");
        System.out.println("  Admin API:   /api/admin/*");
        System.out.println("  User API:    /api/user/*");
        System.out.println("  Booking API: /api/booking/*");
        System.out.println("\nDummy data has been created.");
        System.out.println("You can now test the API using:");
        System.out.println("  - cURL commands");
        System.out.println("  - Postman (import BookMyShow-Postman-Collection.json)");
        System.out.println("  - ./test-api.sh script");
        System.out.println("\nSee API_DOCUMENTATION.md for complete API reference.");
        System.out.println("========================================\n");
    }

    private void initateBooking() {

        scanner = new Scanner(System.in);

        System.out.println("\n\n\nWelcome to the Grand BookMyShow platform");
        Long user_id = userLogin(scanner);
        System.out.println("\n\n\nThe avaialble movies are: ");
        bookingController.getMovies().forEach(movie->{
            System.out.println("\n"+movie.getName()+" \"Features\": "+movie.getScreenFeaturesList().toString());
        });

        System.out.println("Select a movie:");
        String movieSelected = scanner.nextLine();

        List<Show> shows = bookingController.getShows(movieSelected);

        System.out.println("These are the available shows:");
        int i=0;
        for (Show show : shows) {
            System.out.println(
                    i+" "+show.getMovie().getName()+" "+show.getTheater().getName()+" "+show.getScreen().getName()+" "+show.getStartTime()+" "+show.getEndTime()
            );
            i++;
        }
        System.out.println("Select your show index");
        int show_idx = scanner.nextInt();

        Show selected_show = shows.get(show_idx);
        selected_show.getShowSeats().forEach(
                showSeat->{
                    System.out.print(showSeat.getSeat().getId()+(showSeat.getSeatStatus()== SeatStatus.AVAILABLE?'A':'X')+" ");
                    }
        );
        System.out.println("\nSelect your seats and press ok to continue: ");
        List<Long> selected_seat_ids = new ArrayList<>();
        while(true){
            String selected_seat = scanner.next();
            if(selected_seat.equalsIgnoreCase("ok"))
                break;
            selected_seat_ids.add(Long.parseLong(selected_seat));
        }
        //show_id,theater_id,show_seat_ids
        ReserveBookingRequestDto requestDto = new ReserveBookingRequestDto();
        requestDto.setShowId(selected_show.getId());
        requestDto.setUserId(user_id);
        requestDto.setSelectedSeatIds(selected_seat_ids);
        ReserveBookingResponseDto responseDto=  bookingController.reserveBooking(requestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS){
            System.out.println(responseDto.getMessage());
        } else{
            System.out.println(responseDto.getMessage());
        }
    }

    private Long userLogin(Scanner scanner) {
        while(true) {
            System.out.println("Please enter your email id: ");
            String email = scanner.nextLine();
            System.out.println("Please enter your password: ");
            String password = scanner.nextLine();
            LoginUserRequestDto requestDto = new LoginUserRequestDto();
            requestDto.setEmail(email);
            requestDto.setPassword(password);

            LoginUserResponseDto responseDto = userController.LoginUser(requestDto);
            if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS){
                System.out.println("user: "+responseDto.getUser().getName()+" has logged in sucessfully");
                return responseDto.getUser().getId();
            } else{
                System.out.println(responseDto.getMessage());
            }
        }
    }

    public void createDummyData(){
//        Add region to your database
//        addRegions();
//        addTheaters();
//        addScreens();
//        addSeats();
//        addMovies();
//        addShows();
//        addUsers(); //->start from here -> simple -> add users into DB using BcryptLibrary -> make a booking -> reserve tickets -> try to book again -> use redis to handle things.

    }

    private void addUsers() {
        addUser("Vasanth","vasanthkalluru@gmail.com","Abcde123");
        addUser("Sai Charan","vasanthkalluru@gmail.com","Abcde123");
        addUser("Sai Charan","saicharan.kolla@gmail.com","Abcde123");
    }

    private void addUser(String name, String email, String password){
        AddUserRequestDto requestDto = new AddUserRequestDto();
        requestDto.setName(name);
        requestDto.setPassword(password);
        requestDto.setEmail(email);
        AddUserResponseDto responseDto = adminController.addUser(requestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS)
            System.out.println("The user is successfully added: "+name);
        else
            log.error(responseDto.getMessage());
    }

    public void addRegions(){
        addRegion("Hyderabad");
        addRegion("Warangal");
    }

    public Region addRegion(String name){
        AddRegionRequestDto addRegionRequestDto = new AddRegionRequestDto();
        addRegionRequestDto.setName(name);
        AddRegionResponseDto addRegionResponseDto = adminController.addRegion(addRegionRequestDto);
        if(addRegionResponseDto.getResponseStatus()== ResponseStatus.SUCCESS){
            System.out.println("Added the region :"+addRegionRequestDto.getName()+" succesfully");
            return addRegionResponseDto.getRegion();
        } else{
            System.out.println(addRegionResponseDto.getMessage());
            return null;
        }
    }

    public void addTheaters(){
        addTheater("PVR","Warangal");
        addTheater("ASIAN","Hyderabad");
    }

    public void addTheater(String theater_name, String region_name){
        AddTheaterRequestDto theaterRequestDto = new AddTheaterRequestDto();
        theaterRequestDto.setTheater_name(theater_name);
        theaterRequestDto.setRegion_name(region_name);

        AddTheaterResponseDto responseDto =  adminController.addTheater(theaterRequestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS)
                System.out.println("Added Theater: "+theater_name+" in the region:" +region_name+" successfully ");
        else
            System.out.println(responseDto.getMessage());

    }

    public void addScreens(){
        addScreen("Screen 1", "PVR");
        addScreen("Screen 2", "PVR");
        addScreen("Screen 1", "ASIAN");
        addScreen("Screen 2", "ASIAN");
        addScreen("Screen 1", "PVR");
        addScreen("Screen 3", "INOX");
    }

    public void addScreen(String screen_name, String theater_name){
        AddScreenRequestDto requestDto = new AddScreenRequestDto();
        requestDto.setScreen_name(screen_name); requestDto.setTheater_name(theater_name);
        AddScreenResponseDto responseDto = adminController.addScreen(requestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS){
            System.out.println("Added the screen:"+screen_name+" successfully to the theater:"+theater_name);
        } else{
            System.out.println(responseDto.getMessage());
        }
    }

    public void addSeats(){
        List<String> theaterNames =List.of( "PVR","ASIAN");
        List<String> screenNames = List.of("Screen 1","Screen 2");
        String seatTypeName = "Gold";
        for(String theaterName: theaterNames){
            for(String screenName: screenNames){
                for(int i=0;i<100;i++){
                    int row = i/10;
                    int col=i%10;
                    int number =i;
                    addSeat(row,col,number,seatTypeName,theaterName,screenName);
                }
            }
        }
    }

    public void addSeat(int row, int col, int number, String seatTypeName, String theaterName, String screenName){
        AddSeatRequestDto requestDto = new AddSeatRequestDto();
        requestDto.setCol(col);
        requestDto.setRow(row);
        requestDto.setNumber(number);
        requestDto.setSeatTypeName(seatTypeName);
        requestDto.setTheaterName(theaterName);
        requestDto.setScreenName(screenName);

        AddSeatResponseDto responseDto =  adminController.addSeat(requestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS){
            System.out.println("Successfully added the seat"+number+" in the theater: "+theaterName+" with in the screen: "+screenName);
        }
    }

    public void addMovies(){
        List<ScreenFeatures> list = List.of(ScreenFeatures.TWO_D,ScreenFeatures.THREE_D,ScreenFeatures.DOLBY_ATMOS);
        List<String> movies = List.of("Sitar","Akashvaani","Mahavatar Narasimha","Arjun");
        movies.forEach(movie->{addMovie(movie,list);});
    }

    public void addMovie(String movieName, List<ScreenFeatures> movieFeatures){
        AddMovieRequestDto requestDto = new AddMovieRequestDto();
        requestDto.setMovieFeatures(movieFeatures);
        requestDto.setMovieName(movieName);
        AddMovieResponseDto responseDto = adminController.addMovie(requestDto);
        if(responseDto.getResponseStatus()==ResponseStatus.SUCCESS)
            log.info("Added the movie: "+responseDto.getMovie().getName()+" sucessfully");
        else
            log.error(responseDto.getMessage());
    }

    public void addShows(){
        List<String> theaterNames =List.of( "PVR","ASIAN");
        List<String> screenNames = List.of("Screen 1","Screen 2");
        String movieName ="Mahavatar Narasimha";

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR,1);
        calendar.set(Calendar.HOUR_OF_DAY,9);
        calendar.set(Calendar.MINUTE,0);
        calendar.set(Calendar.SECOND,0);

        Date startTime = calendar.getTime();
        calendar.add(Calendar.HOUR_OF_DAY,3);
        Date endTime = calendar.getTime();

        theaterNames.forEach(theater -> {
            screenNames.forEach(
                    screen->{
                        addShow(movieName,theater,screen,startTime,endTime);
                    }
            );
        });

    }

    public void addShow(String movieName,String theaterName,String screenName, Date startDate, Date endDate){
        AddShowRequestDto requestDto = new AddShowRequestDto();
        requestDto.setMovieName(movieName);
        requestDto.setTheaterName(theaterName);
        requestDto.setScreenName(screenName);
        requestDto.setStartTime(startDate);
        requestDto.setEndTime(endDate);

        AddShowResponseDto responseDto =  adminController.addShow(requestDto);
        if(responseDto.getResponseStatus() == ResponseStatus.SUCCESS)
            log.info("Successfully created a show");
        else
            log.error(responseDto.getMessage());
    }

}
