package com.chubb.apac.service;

import com.chubb.apac.api.*;
import com.chubb.apac.domain.*;
import com.chubb.apac.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ClaimService {
 private final ClaimRepository claims;
 private final ClaimStatusHistoryRepository history;
 public ClaimService(ClaimRepository claims, ClaimStatusHistoryRepository history) { this.claims=claims; this.history=history; }

 @Transactional
 public ClaimResponse create(CreateClaimRequest r) {
  Claim c=new Claim(); c.setReferenceNumber("CHB-"+(100000+ThreadLocalRandom.current().nextInt(900000)));
  c.setClaimType(r.claimType()); c.setPolicyNumber(r.policyNumber().trim()); c.setClaimantName(r.claimantName().trim());
  c.setClaimantEmail(r.claimantEmail().trim().toLowerCase()); c.setClaimantPhone(r.claimantPhone().trim());
  c.setIncidentDate(r.incidentDate()); c.setIncidentDescription(r.incidentDescription().trim());
  c.setEstimatedLoss(r.estimatedLoss()); c.setStatus(ClaimStatus.SUBMITTED);
  c=claims.save(c); record(c,null,ClaimStatus.SUBMITTED,"Claim submitted","CLAIMANT");
  return ClaimResponse.from(c);
 }
 @Transactional(readOnly=true) public List<ClaimResponse> list(String email, ClaimStatus status) {
  List<Claim> result = email!=null && !email.isBlank() ? claims.findByClaimantEmailIgnoreCaseOrderByCreatedAtDesc(email)
   : status!=null ? claims.findByStatusOrderByCreatedAtDesc(status) : claims.findAllByOrderByCreatedAtDesc();
  return result.stream().map(ClaimResponse::from).toList();
 }
 @Transactional(readOnly=true) public ClaimResponse get(Long id) { return ClaimResponse.from(find(id)); }
 @Transactional(readOnly=true) public List<HistoryResponse> timeline(Long id) {
  find(id); return history.findByClaimIdOrderByChangedAtAsc(id).stream().map(HistoryResponse::from).toList();
 }
 @Transactional public ClaimResponse assign(Long id, ActionRequest r) {
  Claim c=find(id); ensureActive(c); ClaimStatus old=c.getStatus();
  c.setAssignedTo(r.note()==null || r.note().isBlank()?r.actor():r.note().trim());
  if(c.getStatus()==ClaimStatus.SUBMITTED) c.setStatus(ClaimStatus.UNDER_REVIEW);
  c=claims.save(c); record(c,old,c.getStatus(),"Assigned to "+c.getAssignedTo(),r.actor()); return ClaimResponse.from(c);
 }
 @Transactional public ClaimResponse requestInformation(Long id, InformationRequest r) {
  Claim c=find(id); ensureActive(c); ClaimStatus old=c.getStatus(); c.setRequestedInformation(r.information());
  c.setStatus(ClaimStatus.INFORMATION_REQUESTED); c=claims.save(c);
  record(c,old,c.getStatus(),r.information(),r.actor()); return ClaimResponse.from(c);
 }
 @Transactional public ClaimResponse provideInformation(Long id, InformationRequest r) {
  Claim c=find(id); if(c.getStatus()!=ClaimStatus.INFORMATION_REQUESTED) throw new IllegalStateException("Claim is not awaiting information");
  ClaimStatus old=c.getStatus(); c.setClaimantResponse(r.information()); c.setStatus(ClaimStatus.UNDER_REVIEW);
  c=claims.save(c); record(c,old,c.getStatus(),"Claimant provided requested information",r.actor()); return ClaimResponse.from(c);
 }
 @Transactional public ClaimResponse assess(Long id, ActionRequest r) {
  Claim c=find(id); ensureActive(c); ClaimStatus old=c.getStatus(); c.setStatus(ClaimStatus.UNDER_REVIEW);
  c=claims.save(c); record(c,old,c.getStatus(),r.note()==null?"Assessment started":r.note(),r.actor()); return ClaimResponse.from(c);
 }
 @Transactional public ClaimResponse settle(Long id, ActionRequest r) { return decide(id,r,ClaimStatus.SETTLED); }
 @Transactional public ClaimResponse reject(Long id, ActionRequest r) { return decide(id,r,ClaimStatus.REJECTED); }
 private ClaimResponse decide(Long id, ActionRequest r, ClaimStatus target) {
  Claim c=find(id); ensureActive(c); if(r.note()==null || r.note().isBlank()) throw new IllegalArgumentException("A decision note is required");
  ClaimStatus old=c.getStatus(); c.setStatus(target); c.setDecisionNote(r.note()); c=claims.save(c);
  record(c,old,target,r.note(),r.actor()); return ClaimResponse.from(c);
 }
 private Claim find(Long id) { return claims.findById(id).orElseThrow(()->new EntityNotFoundException("Claim not found: "+id)); }
 private void ensureActive(Claim c) { if(c.getStatus()==ClaimStatus.SETTLED || c.getStatus()==ClaimStatus.REJECTED) throw new IllegalStateException("A completed claim cannot be changed"); }
 private void record(Claim c, ClaimStatus from, ClaimStatus to, String note, String actor) {
  history.save(new ClaimStatusHistory(c.getId(),from,to,note,actor));
 }
}
