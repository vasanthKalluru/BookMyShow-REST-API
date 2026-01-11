package org.vasanth.bookmyshow.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.vasanth.bookmyshow.DTOs.LoginUserRequestDto;
import org.vasanth.bookmyshow.DTOs.LoginUserResponseDto;
import org.vasanth.bookmyshow.DTOs.ResponseStatus;
import org.vasanth.bookmyshow.models.User;
import org.vasanth.bookmyshow.services.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired private UserService userService;

    @PostMapping("/login")
    public LoginUserResponseDto LoginUser(@RequestBody LoginUserRequestDto requestDto){
        LoginUserResponseDto responseDto = new LoginUserResponseDto();
        try {
            User user = userService.userLogin(requestDto.getEmail(), requestDto.getPassword());
            user.setPassword("");
            responseDto.setUser(user);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch(Exception ex){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
            responseDto.setMessage(ex.getMessage());
        }
        return responseDto;
    }
}
