package com.chubb.apac.api;

import com.chubb.apac.domain.ClaimType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateClaimRequest(
 @NotNull ClaimType claimType,
 @NotBlank String policyNumber,
 @NotBlank String claimantName,
 @Email @NotBlank String claimantEmail,
 @NotBlank String claimantPhone,
 @NotNull @PastOrPresent LocalDate incidentDate,
 @NotBlank @Size(max=2000) String incidentDescription,
 @NotNull @DecimalMin("0.01") BigDecimal estimatedLoss
) {}
