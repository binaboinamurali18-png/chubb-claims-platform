package com.chubb.apac.api;

import com.chubb.apac.domain.*;
import java.math.BigDecimal;
import java.time.*;

public record ClaimResponse(Long id, String referenceNumber, ClaimType claimType, String policyNumber,
 String claimantName, String claimantEmail, String claimantPhone, LocalDate incidentDate,
 String incidentDescription, BigDecimal estimatedLoss, ClaimStatus status, String assignedTo,
 String requestedInformation, String claimantResponse, String decisionNote,
 LocalDateTime createdAt, LocalDateTime updatedAt) {
 public static ClaimResponse from(Claim c) {
  return new ClaimResponse(c.getId(),c.getReferenceNumber(),c.getClaimType(),c.getPolicyNumber(),
   c.getClaimantName(),c.getClaimantEmail(),c.getClaimantPhone(),c.getIncidentDate(),
   c.getIncidentDescription(),c.getEstimatedLoss(),c.getStatus(),c.getAssignedTo(),
   c.getRequestedInformation(),c.getClaimantResponse(),c.getDecisionNote(),c.getCreatedAt(),c.getUpdatedAt());
 }
}
