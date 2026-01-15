package com.tripfactory.visaCaseService.service;

import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.repository.UserRepository;
import com.tripfactory.visaCaseService.repository.impl.UserRepositoryImpl;

public class AuthService {

    private UserRepository userRepository;
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public void register(User user) throws IllegalArgumentException {
        if (user == null) {
            throw new IllegalArgumentException("User object cannot be null");
        }
        checkBusinessLogicForRegistration(user);
        if (userRepository.isUserExistByEmailId(user.getEmailId())) {
            throw new IllegalArgumentException("User with email " + user.getEmailId() + " already exists.");
        }
        userRepository.save(user);
    }

    public User login(String email, String password) throws IllegalArgumentException {
        
        User user = userRepository.findUserByEmailId(email);
        if (user == null || !user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid email or password.");
        }
        return user;
    }

    public User getUserByEmail(String email) {
        try {
            if (email == null || email.isEmpty()) {
                throw new IllegalArgumentException("Email cannot be null or empty");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
        return userRepository.findUserByEmailId(email);
    }

    private void checkBusinessLogicForRegistration(User user) {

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
