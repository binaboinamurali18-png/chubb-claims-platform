export type ClaimStatus='SUBMITTED'|'UNDER_REVIEW'|'INFORMATION_REQUESTED'|'SETTLED'|'REJECTED';
export type ClaimType='MOTOR'|'PROPERTY';
export interface Claim {
 id:number; referenceNumber:string; claimType:ClaimType; policyNumber:string; claimantName:string;
 claimantEmail:string; claimantPhone:string; incidentDate:string; incidentDescription:string;
 estimatedLoss:number; status:ClaimStatus; assignedTo?:string; requestedInformation?:string;
 claimantResponse?:string; decisionNote?:string; createdAt:string; updatedAt:string;
}
export interface HistoryItem {id:number;fromStatus?:ClaimStatus;toStatus:ClaimStatus;note:string;actor:string;changedAt:string;}
export interface Dashboard {totalClaims:number;submitted:number;underReview:number;informationRequested:number;settled:number;rejected:number;outstandingLiability:number;}
