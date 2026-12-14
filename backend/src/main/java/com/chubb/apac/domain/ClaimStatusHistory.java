package com.chubb.apac.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="claim_status_history")
public class ClaimStatusHistory {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private Long claimId;
    @Enumerated(EnumType.STRING) private ClaimStatus fromStatus;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private ClaimStatus toStatus;
    @Column(length=2000) private String note;
    private String actor;
    @Column(nullable=false) private LocalDateTime changedAt;
    protected ClaimStatusHistory() {}
    public ClaimStatusHistory(Long claimId, ClaimStatus from, ClaimStatus to, String note, String actor) {
        this.claimId=claimId; this.fromStatus=from; this.toStatus=to; this.note=note; this.actor=actor; this.changedAt=LocalDateTime.now();
    }
    public Long getId(){return id;} public Long getClaimId(){return claimId;}
    public ClaimStatus getFromStatus(){return fromStatus;} public ClaimStatus getToStatus(){return toStatus;}
    public String getNote(){return note;} public String getActor(){return actor;} public LocalDateTime getChangedAt(){return changedAt;}
}
