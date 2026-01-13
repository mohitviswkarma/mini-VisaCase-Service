package com.tripfactory.visaCaseService.model;

import java.time.LocalDateTime;

import com.tripfactory.visaCaseService.enums.DocumentStatus;
import com.tripfactory.visaCaseService.enums.DocumentType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;

@Entity
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "visa_case_id", nullable = false)
    private Long visaCaseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false)
    private DocumentType documentType;

    @Column(name="file_name", nullable = false)
    private String fileName;

    @Column(name="file_path", nullable = false)
    private String filePath;

    @Column(name="file_extension", nullable = false)
    private String fileExtension;

    @Column(name="file_size", nullable = false)
    private Long fileSize;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DocumentStatus status;

    @Column(name = "uploaded_at", nullable = false)
    private LocalDateTime uploadedAt;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "reviewed_by")   //foreign key to User table
    private Long reviewedBy;

    @Column(name = "rejection_reason")
    private String rejectionReason;

      @PrePersist
    protected void onCreate() {
        this.uploadedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = DocumentStatus.UPLOADED;
        }
    }

    protected Document() {}
    
}
