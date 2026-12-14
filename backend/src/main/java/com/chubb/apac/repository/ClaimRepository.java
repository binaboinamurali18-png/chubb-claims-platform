package com.chubb.apac.repository;

import com.chubb.apac.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    List<Claim> findByClaimantEmailIgnoreCaseOrderByCreatedAtDesc(String email);
    List<Claim> findAllByOrderByCreatedAtDesc();
    List<Claim> findByStatusOrderByCreatedAtDesc(ClaimStatus status);
}
