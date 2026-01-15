package com.tripfactory.visaCaseService.service;

import java.sql.Date;
import java.time.LocalDateTime;

import com.tripfactory.visaCaseService.enums.Country;
import com.tripfactory.visaCaseService.enums.VisaStatus;
import com.tripfactory.visaCaseService.enums.VisaType;
import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.model.VisaCases;
import com.tripfactory.visaCaseService.repository.VisaCaseRepository;


public class VisaCaseService {
    // create visacasae

    private VisaCaseRepository visaCaseRepository;
   public VisaCaseService(VisaCaseRepository visaCaseRepository) {
        this.visaCaseRepository = visaCaseRepository;
    }  

    public void CreateVisaCase(User user, Country DestinationCountry,
            Date travelStartDate, Date travelEndDate) {
                try {
                if (user == null) {
                    throw new Exception("User cannot be null");
                }
                if (DestinationCountry == null) {
                    throw new Exception("Destination country cannot be null");
                }
                if (travelStartDate == null || travelEndDate == null) {
                    throw new Exception("Travel dates cannot be null");
                }
                if (travelEndDate.before(travelStartDate)) {
                    throw new Exception("Travel end date cannot be before start date");
                }
                // if(DestinationCountry is not a valid among enum Country){
                //     throw new Exception("Invalid destination country"); 
                // }

                } catch (Exception e) {
                    throw new RuntimeException("Error validating visa case data: " + e.getMessage());
                }

        String caseNumber = "VC" + System.currentTimeMillis();
        /* VisaType visaType = determineVisaType(DestinationCountry); */
        VisaType visaType = VisaType.TOURIST_VISA;
        VisaStatus status = VisaStatus.CREATED;
        /* User agentId = availableAgentBasedOnDestination(DestinationCountry); */
        User agentId = null;
        LocalDateTime assignedAt = LocalDateTime.now();

        VisaCases visaCase = new VisaCases(caseNumber,
                user, DestinationCountry, visaType, status, agentId, assignedAt,
                travelStartDate, travelEndDate);
                visaCaseRepository.save(visaCase);
                System.out.println("Visa case created with case number: " + caseNumber);
    }

    // see visacase status

    // agent see assigned visacase

    // admin assign visacase to agent

    // auto visacase assign to agent when visacase created

    // document handling for visacase

    // logging for visacase

    // notification for visacase

    // Status update for visacase

}
