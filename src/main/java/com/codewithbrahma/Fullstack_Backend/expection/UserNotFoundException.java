package com.codewithbrahma.Fullstack_Backend.expection;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(Long id) {
        super("could not found user with id " + id);

    }
}
