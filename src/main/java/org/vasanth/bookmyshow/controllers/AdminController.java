package org.vasanth.bookmyshow.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.vasanth.bookmyshow.DTOs.*;
import org.vasanth.bookmyshow.Exceptions.RegionAlreadyExistsException;
import org.vasanth.bookmyshow.Repositories.AddShowRequestDto;
import org.vasanth.bookmyshow.models.*;
import org.vasanth.bookmyshow.services.AdminServices;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired private AdminServices adminServices;

    @PostMapping("/region")
    public AddRegionResponseDto addRegion(@RequestBody AddRegionRequestDto regionDto){
        String name = regionDto.getName();
        AddRegionResponseDto addRegionResponseDto = new AddRegionResponseDto();
        try {
            Region region = adminServices.addRegion(name);
            addRegionResponseDto.setRegion(region);
            addRegionResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch(RegionAlreadyExistsException ex){
            addRegionResponseDto.setResponseStatus(ResponseStatus.FAILURE);
            addRegionResponseDto.setMessage(ex.getMessage());
        }
        return addRegionResponseDto;
    }

    @PostMapping("/theater")
    public AddTheaterResponseDto addTheater(@RequestBody AddTheaterRequestDto requestDto){
        String theater_name = requestDto.getTheater_name();
        String region_name = requestDto.getRegion_name();
        AddTheaterResponseDto responseDto = new AddTheaterResponseDto();
        try{
            Theater theater = adminServices.addTheater(theater_name,region_name);
            responseDto.setTheater(theater);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }

    @PostMapping("/screen")
    public AddScreenResponseDto addScreen(@RequestBody AddScreenRequestDto requestDto){
        String screen_name = requestDto.getScreen_name();
        String theater_name = requestDto.getTheater_name();

        AddScreenResponseDto responseDto = new AddScreenResponseDto();
        try{
            Screen screen = adminServices.addScreen(screen_name,theater_name);
            responseDto.setMessage("");
            responseDto.setScreen(screen);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }

    @PostMapping("/seat")
    public AddSeatResponseDto addSeat(@RequestBody AddSeatRequestDto requestDto){

        AddSeatResponseDto responseDto = new AddSeatResponseDto();
        try{
            Seat seat = adminServices.addSeat(
                    requestDto.getNumber(),
                    requestDto.getSeatTypeName(),
                    requestDto.getScreenName(),
                    requestDto.getTheaterName(),
                    requestDto.getRow(),
                    requestDto.getCol()
            );
            responseDto.setSeat(seat);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch(Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }

    @PostMapping("/movie")
    public AddMovieResponseDto addMovie(@RequestBody AddMovieRequestDto requestDto){

        AddMovieResponseDto responseDto = new AddMovieResponseDto();
        try{
            Movie movie = adminServices.addMovie(requestDto.getMovieName(),requestDto.getMovieFeatures());
            responseDto.setMovie(movie);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch(Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }

    @PostMapping("/show")
    public AddShowResponseDto addShow(@RequestBody AddShowRequestDto requestDto){
        AddShowResponseDto responseDto = new AddShowResponseDto();
        try{
            Show show = adminServices.addShow(
                    requestDto.getMovieName(),
                    requestDto.getStartTime(),
                    requestDto.getEndTime(),
                    requestDto.getTheaterName(),
                    requestDto.getScreenName()
            );
            responseDto.setShow(show);
        } catch (Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }

    @PostMapping("/user")
    public AddUserResponseDto addUser(@RequestBody AddUserRequestDto requestDto) {
        AddUserResponseDto responseDto = new AddUserResponseDto();
        try{
            User user = adminServices.addUser(requestDto.getName(),requestDto.getEmail(),requestDto.getPassword());
            responseDto.setUser(user);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch(Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }

        return responseDto;
    }
}
