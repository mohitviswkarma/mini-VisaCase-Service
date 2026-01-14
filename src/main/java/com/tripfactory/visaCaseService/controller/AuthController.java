package com.tripfactory.visaCaseService.controller;

import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.service.AuthService;
import com.tripfactory.visaCaseService.enums.UserType;

public class AuthController {

    // take input and ask for service and provide output
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    public void registerUser(String userName,
            String email,
            String password,
            UserType userType,
            int age,
            String firstName,
            String lastName) {

        try {
            User user = new User(userName, email, password, userType, age, firstName, lastName);
            authService.register(user);
        } catch (Exception e) {
            System.out.println("Registration failed: " + e.getMessage());
        }

    }

    public void loginUser(String email, String password) {
        try {
            User user = authService.login(email, password);
            System.out.println("Login successful for user: " + user.getUserName());
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    /*
     public VisaCases(String caseNumber, User customer, Country destinationCountry, VisaType visaType,
                VisaStatus status, User agentId, LocalDateTime assignedAt,
                Date travelStartDate, Date travelEndDate)
    */

    public void CreateVisaCase(String customerId,
            String destinationCountry,
            String travelStartDate,
            String travelEndDate) {
        //call visa case service to create visa case
        
    }

}
