import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Claim, Dashboard, HistoryItem } from './claim.model';

@Component({
 selector:'app-root', standalone:true, imports:[CommonModule,FormsModule],
 template:`
 <header class="topbar"><div><div class="brand">CHUBB <span>Claims</span></div><small>APAC claims management portal · assessment demo</small></div>
 <div class="role"><label for="role">View as</label><select id="role" [(ngModel)]="role" (change)="refresh()"><option value="CLAIMANT">Claimant</option><option value="OFFICER">Claims officer</option><option value="MANAGER">Manager</option></select></div></header>
 <main>
  <div class="intro"><div><p class="eyebrow">CLAIMS EXPERIENCE</p><h1>{{role==='CLAIMANT'?'Your claims, clearly tracked':role==='OFFICER'?'Claims workbench':'Portfolio overview'}}</h1><p class="muted">{{role==='CLAIMANT'?'Report an incident and follow progress in one place.':role==='OFFICER'?'Review incoming claims and move them through assessment.':'Monitor workload and outstanding estimated exposure.'}}</p></div>
  <button *ngIf="role==='CLAIMANT'" class="primary" (click)="showForm=!showForm">{{showForm?'Close form':'＋ Report a claim'}}</button></div>

  <section *ngIf="role==='MANAGER' && dashboard" class="metrics">
   <article class="metric"><span>Total claims</span><strong>{{dashboard.totalClaims}}</strong></article>
   <article class="metric"><span>Submitted</span><strong>{{dashboard.submitted}}</strong></article>
   <article class="metric"><span>Under review</span><strong>{{dashboard.underReview}}</strong></article>
   <article class="metric"><span>Awaiting information</span><strong>{{dashboard.informationRequested}}</strong></article>
   <article class="metric"><span>Outstanding liability</span><strong>{{dashboard.outstandingLiability | currency:'USD':'symbol':'1.0-0'}}</strong></article>
  </section>

  <section *ngIf="showForm && role==='CLAIMANT'" class="panel">
   <h2>Report an incident</h2>
   <form (ngSubmit)="submitClaim()">
    <div class="formgrid">
     <label>Claim type<select name="claimType" [(ngModel)]="form.claimType"><option value="MOTOR">Motor</option><option value="PROPERTY">Property</option></select></label>
     <label>Policy number<input name="policyNumber" required [(ngModel)]="form.policyNumber"></label>
     <label>Full name<input name="claimantName" required [(ngModel)]="form.claimantName"></label>
     <label>Email<input type="email" name="claimantEmail" required [(ngModel)]="form.claimantEmail"></label>
     <label>Phone<input name="claimantPhone" required [(ngModel)]="form.claimantPhone"></label>
     <label>Incident date<input type="date" name="incidentDate" required [(ngModel)]="form.incidentDate"></label>
     <label>Estimated loss (USD)<input type="number" min="0.01" step="0.01" name="estimatedLoss" required [(ngModel)]="form.estimatedLoss"></label>
     <label class="wide">What happened?<textarea name="incidentDescription" required rows="3" [(ngModel)]="form.incidentDescription"></textarea></label>
    </div><button class="primary" type="submit" [disabled]="busy">Submit claim</button>
   </form>
  </section>

  <div *ngIf="message" class="notice">{{message}}</div>
  <section *ngIf="role!=='MANAGER'" class="panel">
   <div class="sectionhead"><div><h2>{{role==='CLAIMANT'?'Your claims':'Incoming claims'}}</h2><p class="muted">{{claims.length}} record(s)</p></div><button class="secondary" (click)="refresh()">Refresh</button></div>
   <div class="tablewrap"><table><thead><tr><th>Reference</th><th>Type</th><th>Claimant</th><th>Incident</th><th>Est. loss</th><th>Status</th><th></th></tr></thead>
   <tbody><tr *ngFor="let c of claims" [class.selected]="selected?.id===c.id">
    <td><b>{{c.referenceNumber}}</b><small>{{c.policyNumber}}</small></td><td>{{c.claimType}}</td><td>{{c.claimantName}}<small>{{c.claimantEmail}}</small></td><td>{{c.incidentDate}}</td><td>{{c.estimatedLoss | currency:'USD'}}</td>
    <td><span class="status" [attr.data-status]="c.status">{{pretty(c.status)}}</span></td><td><button class="link" (click)="open(c)">View</button></td>
   </tr><tr *ngIf="!claims.length"><td colspan="7" class="empty">No claims found.</td></tr></tbody></table></div>
  </section>

  <section *ngIf="selected" class="panel detail">
   <div class="sectionhead"><div><p class="eyebrow">CLAIM DETAIL</p><h2>{{selected.referenceNumber}}</h2></div><button class="secondary" (click)="selected=null">Close</button></div>
   <div class="detailgrid"><div><span>Claimant</span><b>{{selected.claimantName}}</b></div><div><span>Policy</span><b>{{selected.policyNumber}}</b></div><div><span>Type</span><b>{{selected.claimType}}</b></div><div><span>Estimated loss</span><b>{{selected.estimatedLoss | currency:'USD'}}</b></div></div>
   <p>{{selected.incidentDescription}}</p>
   <div *ngIf="selected.requestedInformation" class="callout"><b>Information requested:</b> {{selected.requestedInformation}}</div>
   <div *ngIf="selected.claimantResponse" class="callout"><b>Claimant response:</b> {{selected.claimantResponse}}</div>
   <div *ngIf="role==='CLAIMANT' && selected.status==='INFORMATION_REQUESTED'" class="actionbox"><h3>Provide additional information</h3><textarea rows="3" [(ngModel)]="responseText" placeholder="Enter the requested details"></textarea><button class="primary" (click)="act('provide-information',responseText)">Send information</button></div>
   <div *ngIf="role==='OFFICER' && selected.status!=='SETTLED' && selected.status!=='REJECTED'" class="actionbox"><h3>Officer actions</h3>
    <div class="actions"><button class="secondary" (click)="act('assign','officer@chubb.com')">Assign to me</button><button class="secondary" (click)="act('assess','Assessment started')">Start / continue review</button></div>
    <textarea rows="2" [(ngModel)]="actionText" placeholder="Request information or add a decision note"></textarea>
    <div class="actions"><button class="secondary" (click)="act('request-information',actionText)">Request information</button><button class="primary" (click)="act('settle',actionText)">Settle claim</button><button class="danger" (click)="act('reject',actionText)">Reject claim</button></div>
   </div>
   <h3>Status timeline</h3><div class="timeline"><div *ngFor="let h of timelineItems" class="event"><b>{{pretty(h.toStatus)}}</b><span>{{h.note}} · {{h.actor}}</span><small>{{h.changedAt | date:'medium'}}</small></div></div>
  </section>
  <section *ngIf="role==='MANAGER' && dashboard" class="panel"><h2>Portfolio status</h2><div class="barrow" *ngFor="let item of statusRows"><span>{{item.label}}</span><div class="bar"><i [style.width.%]="dashboard.totalClaims ? item.value/dashboard.totalClaims*100 : 0"></i></div><b>{{item.value}}</b></div><p class="muted">Outstanding liability is the sum of estimated loss for claims that are not settled or rejected. Values are illustrative and not an accounting reserve.</p></section>
 </main><footer>Chubb APAC Engineering · Local assessment implementation · Demo data only</footer>
 `,
})
export class AppComponent implements OnInit {
 private api=inject(ApiService);
 role='CLAIMANT'; claims:Claim[]=[]; selected:Claim|null=null; timelineItems:HistoryItem[]=[];
 dashboard:Dashboard|null=null; showForm=false; busy=false; message=''; responseText=''; actionText='';
 form:any={claimType:'MOTOR',policyNumber:'',claimantName:'',claimantEmail:'',claimantPhone:'',incidentDate:new Date().toISOString().slice(0,10),incidentDescription:'',estimatedLoss:1000};
 get statusRows(){if(!this.dashboard)return [];return [{label:'Submitted',value:this.dashboard.submitted},{label:'Under review',value:this.dashboard.underReview},{label:'Information requested',value:this.dashboard.informationRequested},{label:'Settled',value:this.dashboard.settled},{label:'Rejected',value:this.dashboard.rejected}];}
 ngOnInit(){this.refresh();}
 refresh(){this.selected=null;this.message='';if(this.role==='MANAGER'){this.api.dashboard().subscribe({next:d=>this.dashboard=d,error:e=>this.fail(e)});}else{this.api.claims().subscribe({next:c=>this.claims=c,error:e=>this.fail(e)});}}
 submitClaim(){this.busy=true;this.api.create(this.form).subscribe({next:c=>{this.busy=false;this.showForm=false;this.message=`Claim ${c.referenceNumber} submitted successfully.`;this.form={...this.form,policyNumber:'',incidentDescription:'',estimatedLoss:1000};this.refresh();},error:e=>{this.busy=false;this.fail(e);}});}
 open(c:Claim){this.selected=c;this.api.get(c.id).subscribe({next:x=>this.selected=x,error:e=>this.fail(e)});this.api.timeline(c.id).subscribe({next:x=>this.timelineItems=x,error:e=>this.fail(e)});}
 act(action:string,note:string){if(!this.selected)return;const payload=action==='request-information'||action==='provide-information'?{actor:this.role==='CLAIMANT'?'CLAIMANT':'officer@chubb.com',information:note}:{actor:'officer@chubb.com',note};this.api.action(this.selected.id,action,payload).subscribe({next:c=>{this.selected=c;this.message=`Claim updated: ${this.pretty(c.status)}.`;this.open(c);this.refreshListOnly();},error:e=>this.fail(e)});}
 refreshListOnly(){if(this.role!=='MANAGER')this.api.claims().subscribe({next:c=>this.claims=c});}
 pretty(s:string){return s.replaceAll('_',' ').toLowerCase().replace(/\w/g,x=>x.toUpperCase());}
 fail(e:any){this.message=e?.error?.error||e?.error?.message||'Something went wrong. Check that the backend is running.';}
}
