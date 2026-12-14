package com.chubb.apac.config;

import com.chubb.apac.domain.*;
import com.chubb.apac.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(ClaimRepository repo, ClaimStatusHistoryRepository history) {
  return args -> {
   if(repo.count()>0) return;
   Claim c=new Claim(); c.setReferenceNumber("CHB-100001"); c.setClaimType(ClaimType.MOTOR);
   c.setPolicyNumber("MTR-APAC-001");c.setClaimantName("Alex Tan");c.setClaimantEmail("alex@example.com");
   c.setClaimantPhone("+65 9000 0000");c.setIncidentDate(LocalDate.now().minusDays(3));
   c.setIncidentDescription("Rear-end collision at a traffic signal. No injuries reported.");
   c.setEstimatedLoss(new BigDecimal("4200.00"));c.setStatus(ClaimStatus.SUBMITTED);c=repo.save(c);
   history.save(new ClaimStatusHistory(c.getId(),null,ClaimStatus.SUBMITTED,"Demo claim seeded","SYSTEM"));
   Claim p=new Claim();p.setReferenceNumber("CHB-100002");p.setClaimType(ClaimType.PROPERTY);
   p.setPolicyNumber("PROP-APAC-002");p.setClaimantName("Jamie Lee");p.setClaimantEmail("jamie@example.com");
   p.setClaimantPhone("+61 400 000 000");p.setIncidentDate(LocalDate.now().minusDays(7));
   p.setIncidentDescription("Water damage following a burst pipe in the kitchen.");
   p.setEstimatedLoss(new BigDecimal("12500.00"));p.setStatus(ClaimStatus.UNDER_REVIEW);p.setAssignedTo("officer@chubb.com");p=repo.save(p);
   history.save(new ClaimStatusHistory(p.getId(),null,ClaimStatus.SUBMITTED,"Demo claim seeded","SYSTEM"));
   history.save(new ClaimStatusHistory(p.getId(),ClaimStatus.SUBMITTED,ClaimStatus.UNDER_REVIEW,"Assigned for review","SYSTEM"));
  };
 }
}
