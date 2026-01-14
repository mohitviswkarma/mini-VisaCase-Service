package com.tripfactory.visaCaseService.enums;

public enum VisaStatus {
    CREATED,
    DOCS_UPLOAD_IN_PROGRESS,
    DOCS_UPLOADED,
    ASSIGNED_TO_AGENT,
    DOCS_IN_REVIEW,
    DOCS_APPROVED,
    DOCS_REJECTED,
    VISACASE_SUBMITTED,
    VISA_APPROVED,
    VISA_REJECTED,
    COMPLETED,
    PENDING
}

/*

-ASSIGNED_TO_AGENT
    Case has been assigned to an agent
    Agent has not yet started review
    SLA timer starts from this state

-DOCS_IN_REVIEW
    Agent is actively reviewing the documents
    Agent can approve/reject individual documents or entire case
*/