package com.tripfactory.visaCaseService.model;

import java.sql.Date;
import java.time.LocalDateTime;

import com.tripfactory.visaCaseService.enums.Country;
import com.tripfactory.visaCaseService.enums.VisaStatus;
import com.tripfactory.visaCaseService.enums.VisaType;

import jakarta.persistence.*;

@Entity
@Table(name = "visacases",
        indexes= {
            @Index(name = "idx_visacases_status", columnList = "visa_status"),
            @Index(name = "idx_visacases_customer", columnList = "customer_id"),
            @Index(name = "idx_visacases_agent", columnList = "agent_id"),
            @Index(name = "idx_visacases_status_updated", columnList = "status_updated_at")
        }
) 
public class VisaCases {
    @Id
    @Column(name = "visa_case_id", updatable = false, nullable = false)
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  visaCaseId;

    @Column(name = "case_number", nullable = false, unique = true)
    private String caseNumber;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "user_id" )
    private User customer;

    @Enumerated(EnumType.STRING)
    @Column(name = "destination_country", nullable = false)
    private Country destinationCountry;


    @Enumerated(EnumType.STRING)
    @Column(name = "visa_type", nullable = false)
    private VisaType visaType;

    @Enumerated(EnumType.STRING)
    @Column(name = "visa_status", nullable = false)
    private VisaStatus status;

    @ManyToOne
    @JoinColumn(name = "agent_id", referencedColumnName = "user_id" )
    private User agentId;

    //When the case was last (currently) assigned
    //Copied from case_assignments.assigned_at
    @Column(name = "assigned_at", nullable = true)
    private LocalDateTime assignedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "status_updated_at", nullable = false)
    private LocalDateTime statusUpdatedAt;

    @Column(name = "travel_start_date", nullable = false)
    private Date travelStartDate;

    @Column(name = "travel_end_date", nullable = false)
    private Date travelEndDate;

    protected VisaCases() {}

    // before creating VisaCase need to check age and other business logic eg. startdate and enddate , visatype, sourceCountry != Desti...
   public VisaCases(String caseNumber, User customer, Country destinationCountry, VisaType visaType,
              VisaStatus status, User agentId, LocalDateTime assignedAt,
              Date travelStartDate, Date travelEndDate) {
        this.caseNumber = caseNumber;
        this.customer =customer;
        this.destinationCountry = destinationCountry;
        this.visaType = visaType;
        this.status = status;
        this.agentId = agentId;
        this.assignedAt = assignedAt;
        this.createdAt = LocalDateTime.now();
        this.statusUpdatedAt = LocalDateTime.now();
        this.travelStartDate = travelStartDate;
        this.travelEndDate = travelEndDate;
    }


    //getters
    public Long getVisaCaseId() {
        return visaCaseId;
    }
    public String getCaseNumber() {
        return caseNumber;
    }
    public User getCustomer() {
        return customer;
    }

    public Country getDestinationCountry() {
        return destinationCountry;
    }

    public VisaType getVisaType() {
        return visaType;
    }   
    public VisaStatus getStatus() {
        return status;      
    }

    public User getAgentId() {
        return agentId;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getStatusUpdatedAt() {
        return statusUpdatedAt;
    }

    public Date getTravelStartDate() {
        return travelStartDate;
    }

    public Date getTravelEndDate() {
        return travelEndDate;
    }

    public void setStatus(VisaStatus status) {
        this.status = status;
    }

    


}
