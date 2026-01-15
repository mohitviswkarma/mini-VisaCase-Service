package com.tripfactory.visaCaseService.controller;

import java.sql.Date;

import com.tripfactory.visaCaseService.enums.Country;
import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.service.VisaCaseService;

public class VisaCaseController {

    VisaCaseService visaCaseService;
    
   public  VisaCaseController(VisaCaseService visaCaseService) {
        this.visaCaseService = visaCaseService;
    }

    public void CreateVisaCase(User user, String DestinationCountry,
            String travelStartDate, String travelEndDate) {

                try {
                    Country country =   Country.fromString(DestinationCountry); 
                    Date startDate = Date.valueOf(travelStartDate); //yyyy-MM-dd
                    Date endDate = Date.valueOf(travelEndDate); //yyyy-MM-dd
                    visaCaseService.CreateVisaCase(user, country, startDate, endDate);   
                       
                } catch (Exception e) {
                    throw new RuntimeException("Error creating visa case: " + e.getMessage());
                }
        }
}
