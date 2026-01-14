package com.tripfactory.visaCaseService.model;


import java.time.LocalDateTime;

import com.tripfactory.visaCaseService.enums.AuditAction;
import com.tripfactory.visaCaseService.enums.EntityType;

import jakarta.persistence.*;

@Entity
@Table(
    name = "audit_logs",
    indexes = {
        @Index(name = "idx_audit_entity", columnList = "entity_type, entity_id"),
        @Index(name = "idx_audit_user", columnList = "user_id"),
        @Index(name = "idx_audit_timestamp", columnList = "event_timestamp")
    }
)
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "entity_type", nullable = false, length = 50)
    private EntityType entityType;

    @Column(name = "entity_id", nullable = false)
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(name = "action", nullable = false, length = 100)
    private AuditAction action;

    @Column(name = "old_value", columnDefinition = "TEXT")
    private String oldValue;

    @Column(name = "new_value", columnDefinition = "TEXT")
    private String newValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "event_timestamp", nullable = false, updatable = false)
    private LocalDateTime eventTimestamp;

    @Column(name = "metadata", columnDefinition = "jsonb")
    private String metadata;

    @PrePersist
    protected void onCreate() {
        this.eventTimestamp = LocalDateTime.now();
    }

    protected AuditLog() {
    }

    public AuditLog(EntityType entityType, 
        Long entityId, AuditAction action, 
        String oldValue, String newValue, User user, String metadata) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.action = action;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.user = user;
        this.metadata = metadata;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public EntityType getEntityType() {
        return entityType;
    }

    public User getUser() {
        return user;
    }

}
