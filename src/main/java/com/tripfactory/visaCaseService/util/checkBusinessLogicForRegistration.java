package com.tripfactory.visaCaseService.util;

import com.tripfactory.visaCaseService.model.User;

public class checkBusinessLogicForRegistration {
    

    public void checkBusinessLogicForRegistration(User user) {

        if (user.getUserType() == null) {
            throw new IllegalArgumentException("User type cannot be null");
        }

        if (user.getEmailId() == null || !user.getEmailId().contains("@")) {
            throw new IllegalArgumentException("Invalid email ID");
        }

        if (user.getPassword() == null || user.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }

        if(user.getAge() < 18) {
            throw new IllegalArgumentException("User must be at least 18 years old to register");
        }


    }
}
