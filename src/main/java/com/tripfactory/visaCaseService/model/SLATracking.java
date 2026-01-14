package com.tripfactory.visaCaseService.model;

import com.tripfactory.visaCaseService.util.TimeRange;

import jakarta.persistence.*;

@Entity
@Table(
    name = "sla_tracking",
    indexes = {
        @Index(name = "idx_sla_visa_case", columnList = "visa_case_id"),
        @Index(name = "idx_sla_status_breached", columnList = "status, is_breached"),
        @Index(name = "idx_sla_entered_at", columnList = "entered_at")
    }
)

public class SLATracking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "visa_case_id",nullable = false)
    private VisaCases visaCaseId;

    @OneToOne
    @JoinColumn(name = "visa_status", nullable = false)
    private VisaCases status;

   
    @AttributeOverrides({
        @AttributeOverride(name = "enteredAt", column = @Column(name = "customer_entered_at")),
        @AttributeOverride(name = "exitedAt", column = @Column(name = "customer_exited_at"))
    })
    private TimeRange customerTime;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "enteredAt", column = @Column(name = "agent_entered_at")),
        @AttributeOverride(name = "exitedAt", column = @Column(name = "agent_exited_at"))
    })
    private TimeRange agentTime;

    /*
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "enteredAt", column = @Column(name = "agent_entered_at")),
        @AttributeOverride(name = "exitedAt", column = @Column(name = "agent_exited_at"))
    })
    private TimeRange SystemTime;
    */

    @Column(name = "duration_hours")
    private Long durationHours;

    @Column(name = "sla_limit_hours", nullable = false)
    private Long slaLimitHours;

    @Column(name = "is_breached", nullable = false)
    private boolean isBreached = false;

    protected SLATracking() {
    }

    public SLATracking(VisaCases visaCaseId, VisaCases status, TimeRange customerTime,
                      TimeRange agentTime, Long slaLimitHours) {
        this.visaCaseId = visaCaseId;
        this.status = status;
        this.customerTime = customerTime;
        this.agentTime = agentTime;
        this.slaLimitHours = slaLimitHours;
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public VisaCases getVisaCaseId() {
        return visaCaseId;
    }
    
    public void setVisaCaseId(VisaCases visaCaseId) {
        this.visaCaseId = visaCaseId;
    }
    
    public VisaCases getStatus() {
        return status;
    }
    
    public void setStatus(VisaCases status) {
        this.status = status;
    }
    
    public TimeRange getCustomerTime() {
        return customerTime;
    }
    
    public void setCustomerTime(TimeRange customerTime) {
        this.customerTime = customerTime;
    }
    
    public TimeRange getAgentTime() {
        return agentTime;
    }
    
    public void setAgentTime(TimeRange agentTime) {
        this.agentTime = agentTime;
    }
    
    public Long getDurationHours() {
        return durationHours;
    }
    
    public void setDurationHours(Long durationHours) {
        this.durationHours = durationHours;
    }
    
    public Long getSlaLimitHours() {
        return slaLimitHours;
    }
    
    public void setSlaLimitHours(Long slaLimitHours) {
        this.slaLimitHours = slaLimitHours;
    }
    
    public boolean isBreached() {
        return isBreached;
    }
    
    public void setBreached(boolean breached) {
        isBreached = breached;
    }
    
    /*
    
Create entry when case enters a state
Update entry when case exits state
Calculate is_breached = (duration_seconds > sla_limit_seconds) OR 
        (current_time - entered_at > sla_limit_seconds for active states)

    */
   
}
