# Architecture

## Context
One Angular application serves claimant, claims officer, and manager experiences. The backend exposes REST endpoints and persists claims and status history.

## Components
- `ClaimController`: claimant and staff claim operations
- `DashboardController`: management metrics
- `ClaimService`: validation and workflow orchestration
- `ClaimRepository`: persistence and filtering
- `ClaimStatusHistory`: durable transition timeline
- Angular `ApiService`: typed HTTP access
- Angular `AppComponent`: role-based navigation and views

## Main entities
- Claim: policy number, claimant contact, claim type, incident details, estimated loss, status, assignee, requested information and timestamps
- ClaimStatusHistory: previous/new status, note, actor and event time

## Workflow
`SUBMITTED -> UNDER_REVIEW -> (INFORMATION_REQUESTED -> UNDER_REVIEW) -> SETTLED | REJECTED`

A claim can be assigned while under review. Terminal states cannot be changed by the workflow endpoints.

## Communication
REST/HTTP is appropriate for commands where the user needs an immediate result (submit, assign, request information, settle). A future Kafka event stream should carry `ClaimSubmitted`, `ClaimAssigned`, `ClaimInformationProvided`, `ClaimSettled`, and `ClaimRejected` to notification, analytics, and finance consumers.

For reliable event publication, write the event to an outbox table in the same database transaction as the claim update; a separate publisher relays it to Kafka. Consumers should be idempotent.

## Trade-offs and next steps
- Modular monolith over microservices: simplest reliable local demo; clear packages preserve later extraction boundaries.
- H2 over PostgreSQL: easy setup; replace with PostgreSQL and Flyway in a production-like environment.
- Demo role selector: supports both user journeys in one browser; replace with OIDC/JWT and server-side role authorization.
- Add pagination, optimistic locking, attachment storage, policy validation, currency/market configuration, SLA timers, PII controls, structured logs, metrics, tracing, and integration tests.
