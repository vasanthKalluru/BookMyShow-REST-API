package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginUserRequestDto {
    private String name;
    private String email;
    private String password;
}
