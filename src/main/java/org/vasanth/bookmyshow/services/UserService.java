package org.vasanth.bookmyshow.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.vasanth.bookmyshow.Exceptions.UserNotFoundException;
import org.vasanth.bookmyshow.Exceptions.passwordMismatchException;
import org.vasanth.bookmyshow.Repositories.UserRepository;
import org.vasanth.bookmyshow.models.User;

import java.util.Optional;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    public User userLogin( String email, String password){
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isEmpty())
            throw new UserNotFoundException("The user with given name is not found.");

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        if(bCryptPasswordEncoder.matches(password,userOptional.get().getPassword())){
            return userOptional.get();
        } else{
            throw new passwordMismatchException("The password does not match. please try again.");
        }
    }
}
