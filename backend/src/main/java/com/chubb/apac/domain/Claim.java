package com.chubb.apac.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "claims")
public class Claim {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true) private String referenceNumber;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private ClaimType claimType;
    @Column(nullable = false) private String policyNumber;
    @Column(nullable = false) private String claimantName;
    @Column(nullable = false) private String claimantEmail;
    @Column(nullable = false) private String claimantPhone;
    @Column(nullable = false) private LocalDate incidentDate;
    @Column(nullable = false, length = 2000) private String incidentDescription;
    @Column(nullable = false, precision = 14, scale = 2) private BigDecimal estimatedLoss;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private ClaimStatus status;
    private String assignedTo;
    @Column(length = 2000) private String requestedInformation;
    @Column(length = 2000) private String claimantResponse;
    @Column(length = 2000) private String decisionNote;
    @Column(nullable = false) private LocalDateTime createdAt;
    @Column(nullable = false) private LocalDateTime updatedAt;

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = createdAt; }
    @PreUpdate void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getReferenceNumber(){return referenceNumber;} public void setReferenceNumber(String v){referenceNumber=v;}
    public ClaimType getClaimType(){return claimType;} public void setClaimType(ClaimType v){claimType=v;}
    public String getPolicyNumber(){return policyNumber;} public void setPolicyNumber(String v){policyNumber=v;}
    public String getClaimantName(){return claimantName;} public void setClaimantName(String v){claimantName=v;}
    public String getClaimantEmail(){return claimantEmail;} public void setClaimantEmail(String v){claimantEmail=v;}
    public String getClaimantPhone(){return claimantPhone;} public void setClaimantPhone(String v){claimantPhone=v;}
    public LocalDate getIncidentDate(){return incidentDate;} public void setIncidentDate(LocalDate v){incidentDate=v;}
    public String getIncidentDescription(){return incidentDescription;} public void setIncidentDescription(String v){incidentDescription=v;}
    public BigDecimal getEstimatedLoss(){return estimatedLoss;} public void setEstimatedLoss(BigDecimal v){estimatedLoss=v;}
    public ClaimStatus getStatus(){return status;} public void setStatus(ClaimStatus v){status=v;}
    public String getAssignedTo(){return assignedTo;} public void setAssignedTo(String v){assignedTo=v;}
    public String getRequestedInformation(){return requestedInformation;} public void setRequestedInformation(String v){requestedInformation=v;}
    public String getClaimantResponse(){return claimantResponse;} public void setClaimantResponse(String v){claimantResponse=v;}
    public String getDecisionNote(){return decisionNote;} public void setDecisionNote(String v){decisionNote=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
