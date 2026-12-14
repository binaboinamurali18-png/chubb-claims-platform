package com.chubb.apac.api;

import com.chubb.apac.domain.*;
import java.time.LocalDateTime;

public record HistoryResponse(Long id, ClaimStatus fromStatus, ClaimStatus toStatus, String note, String actor, LocalDateTime changedAt) {
 public static HistoryResponse from(ClaimStatusHistory h) {
  return new HistoryResponse(h.getId(),h.getFromStatus(),h.getToStatus(),h.getNote(),h.getActor(),h.getChangedAt());
 }
}
