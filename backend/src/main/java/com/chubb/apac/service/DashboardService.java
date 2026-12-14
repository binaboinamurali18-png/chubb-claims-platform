package com.chubb.apac.service;

import com.chubb.apac.domain.*;
import com.chubb.apac.repository.ClaimRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;

@Service
public class DashboardService {
 private final ClaimRepository repository;
 public DashboardService(ClaimRepository repository){this.repository=repository;}
 public Map<String,Object> summary(){
  List<Claim> all=repository.findAll();
  long submitted=all.stream().filter(c->c.getStatus()==ClaimStatus.SUBMITTED).count();
  long review=all.stream().filter(c->c.getStatus()==ClaimStatus.UNDER_REVIEW).count();
  long info=all.stream().filter(c->c.getStatus()==ClaimStatus.INFORMATION_REQUESTED).count();
  long settled=all.stream().filter(c->c.getStatus()==ClaimStatus.SETTLED).count();
  long rejected=all.stream().filter(c->c.getStatus()==ClaimStatus.REJECTED).count();
  BigDecimal exposure=all.stream().filter(c->c.getStatus()!=ClaimStatus.SETTLED && c.getStatus()!=ClaimStatus.REJECTED)
   .map(Claim::getEstimatedLoss).reduce(BigDecimal.ZERO,BigDecimal::add);
  Map<String,Object> m=new LinkedHashMap<>(); m.put("totalClaims",all.size());m.put("submitted",submitted);
  m.put("underReview",review);m.put("informationRequested",info);m.put("settled",settled);
  m.put("rejected",rejected);m.put("outstandingLiability",exposure);return m;
 }
}
