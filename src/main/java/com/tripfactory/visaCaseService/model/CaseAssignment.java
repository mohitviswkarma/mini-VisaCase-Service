package com.tripfactory.visaCaseService.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "case_assignments",
        indexes = {
            @Index(name="idx_visa_case_id", columnList = "visa_case_id"),
            @Index(name="idx_agent_id_is_current", columnList = "agent_id, is_current"),
            @Index(name="idx_assigned_at", columnList = "assigned_at")
        }
)
public class CaseAssignment { 

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @OneToOne
    @JoinColumn(name = "visa_case_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private VisaCases visaCaseId;

    @OneToOne
    @JoinColumn(name = "agent_id", nullable = false)
    private User agentId;

    @Column(name = "assigned_at", nullable = false)
    private LocalDateTime assignedAt;

    @OneToOne
    @JoinColumn(name = "assigned_by", nullable = false)
    private User assignedBy;  //customer or admin or agent-to-agent reassignment

    // I am not very clear about is_current field.
    //  Assuming it indicates if the assignment is currently active.
    @Column(name = "is_current", nullable = false)
    private boolean isCurrent = true;

    @Column(name="unassigned_at", nullable = true)
    private LocalDateTime unassignedAt;

    @Column(name="notes", nullable = true, columnDefinition = "TEXT")
    private String notes;

    protected CaseAssignment() {
    }

    public CaseAssignment(Long id, VisaCases visaCaseId, User agentId, LocalDateTime assignedAt, User assignedBy, boolean isCurrent, LocalDateTime unassignedAt, String notes) {
        this.id = id;
        this.visaCaseId = visaCaseId;
        this.agentId = agentId;
        this.assignedAt = assignedAt;
        this.assignedBy = assignedBy;
        this.isCurrent = isCurrent;
        this.unassignedAt = unassignedAt;
        this.notes = notes;
    }

    //Getters
    public Long getId() {
        return id;
    }
    public VisaCases getVisaCaseId() {
        return visaCaseId;
    }
    public User getAgentId() {
        return agentId;
    }
    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }
    public User getAssignedBy() {
        return assignedBy;
    }

    public boolean isCurrent() {
        return isCurrent;
    }

    public LocalDateTime getUnassignedAt() {
        return unassignedAt;
    }

    public String getNotes() {
        return notes;
    }



}
