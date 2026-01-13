package com.tripfactory.visaCaseService.util;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class TimeRange {

    @Column(name = "entered_at", nullable = false)
    private LocalDateTime enteredAt;

    @Column(name = "exited_at")
    private LocalDateTime exitedAt;

    TimeRange() {}

    TimeRange(LocalDateTime enteredAt, LocalDateTime exitedAt) {
        this.enteredAt = enteredAt;
        this.exitedAt = exitedAt;
    }
}
