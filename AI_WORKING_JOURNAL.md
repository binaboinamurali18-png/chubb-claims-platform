# AI Working Journal

Keep this file updated during development. The entries below document the initial implementation decisions; add dated entries as you continue.

## Initial direction
- Asked AI to translate the assessment brief into a small, demonstrable claims workflow.
- Accepted: claimant submission and tracking, officer queue and assessment, manager dashboard, status timeline.
- Accepted: Java 17 + Spring Boot backend and Angular frontend to align with the candidate's local Java environment and the brief's required Angular frontend.
- Accepted: H2 for frictionless local execution.
- Challenged/limited: a full distributed microservice + Kafka implementation would add setup and failure modes disproportionate to the 2–3 hour target. Chose a modular monolith and REST for the working demo.
- Overrode: did not claim production-grade authentication. The role selector is explicitly demo-only.
- Next improvement: add Spring Security/OIDC, PostgreSQL migrations, transactional outbox + Kafka, automated integration tests, and deployment manifests.

## Candidate review checklist
- [ ] Verify every generated class and explain its purpose.
- [ ] Run backend tests and frontend build.
- [ ] Make at least 3 meaningful commits in Git, describing actual changes.
- [ ] Add your own dated AI interactions and decisions.
- [ ] Never present demo role switching as real authorization.
