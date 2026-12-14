# API examples

Create a claim:
```bash
curl -X POST http://localhost:8080/api/claims -H 'Content-Type: application/json' -d '{"claimType":"MOTOR","policyNumber":"MTR-123","claimantName":"Taylor Wong","claimantEmail":"taylor@example.com","claimantPhone":"+65 90000000","incidentDate":"2026-12-10","incidentDescription":"Vehicle was damaged in a parking lot.","estimatedLoss":2500}'
```

List claims: `GET /api/claims`

Manager summary: `GET /api/dashboard/summary`
