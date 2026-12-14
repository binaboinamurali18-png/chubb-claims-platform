package com.chubb.apac.api;

import com.chubb.apac.domain.ClaimStatus;
import com.chubb.apac.service.ClaimService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/claims")
public class ClaimController {
 private final ClaimService service;
 public ClaimController(ClaimService service){this.service=service;}
 @PostMapping public ClaimResponse create(@Valid @RequestBody CreateClaimRequest r){return service.create(r);}
 @GetMapping public List<ClaimResponse> list(@RequestParam(required=false) String email,@RequestParam(required=false) ClaimStatus status){return service.list(email,status);}
 @GetMapping("/{id}") public ClaimResponse get(@PathVariable Long id){return service.get(id);}
 @GetMapping("/{id}/timeline") public List<HistoryResponse> timeline(@PathVariable Long id){return service.timeline(id);}
 @PostMapping("/{id}/assign") public ClaimResponse assign(@PathVariable Long id,@Valid @RequestBody ActionRequest r){return service.assign(id,r);}
 @PostMapping("/{id}/request-information") public ClaimResponse request(@PathVariable Long id,@Valid @RequestBody InformationRequest r){return service.requestInformation(id,r);}
 @PostMapping("/{id}/provide-information") public ClaimResponse provide(@PathVariable Long id,@Valid @RequestBody InformationRequest r){return service.provideInformation(id,r);}
 @PostMapping("/{id}/assess") public ClaimResponse assess(@PathVariable Long id,@Valid @RequestBody ActionRequest r){return service.assess(id,r);}
 @PostMapping("/{id}/settle") public ClaimResponse settle(@PathVariable Long id,@Valid @RequestBody ActionRequest r){return service.settle(id,r);}
 @PostMapping("/{id}/reject") public ClaimResponse reject(@PathVariable Long id,@Valid @RequestBody ActionRequest r){return service.reject(id,r);}
}
