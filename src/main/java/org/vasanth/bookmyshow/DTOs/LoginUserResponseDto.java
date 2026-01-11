package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.vasanth.bookmyshow.models.User;

@Getter
@Setter
public class LoginUserResponseDto {
    private User user;
    private ResponseStatus responseStatus;
    private String message;
}
