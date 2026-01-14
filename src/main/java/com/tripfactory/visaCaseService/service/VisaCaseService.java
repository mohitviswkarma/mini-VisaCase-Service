package com.tripfactory.visaCaseService.service;

import java.sql.Date;
import java.time.LocalDateTime;

import com.tripfactory.visaCaseService.enums.Country;
import com.tripfactory.visaCaseService.enums.VisaStatus;
import com.tripfactory.visaCaseService.enums.VisaType;
import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.model.VisaCases;

public class VisaCaseService {
            //VisaCase

            //create visacasae
 /*
    public VisaCases(String caseNumber, User customer, Country destinationCountry, VisaType visaType,
              VisaStatus status, User agentId, LocalDateTime assignedAt,
              Date travelStartDate, Date travelEndDate) {
 */
 public void CreateVisaCase(User user, Country DestinationCountry,
         Date travelStartDate, Date travelEndDate) {

     String caseNumber = "VC" + System.currentTimeMillis();
     /*  VisaType visaType = determineVisaType(DestinationCountry); */
     VisaType visaType = VisaType.TOURIST_VISA;
     VisaStatus status = VisaStatus.CREATED;
     /*    User agentId = availableAgentBasedOnDestination(DestinationCountry);*/
        User agentId = null; 
        LocalDateTime assignedAt = LocalDateTime.now();

    VisaCases visaCase = new VisaCases(caseNumber, 
        user, DestinationCountry, visaType, status, agentId, assignedAt, 
        travelStartDate, travelEndDate);

    //persist visaCase to database
    //visaCaseRepository.save(visaCase);


 }

            //see visacase status

            //agent see assigned visacase

            //admin assign visacase to agent

            //auto visacase assign to agent when visacase created

            //document handling for visacase

            //logging for visacase

            //notification for visacase

            //Status update for visacase


}
