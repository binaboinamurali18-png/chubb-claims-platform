import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Claim, Dashboard, HistoryItem } from './claim.model';

@Injectable({providedIn:'root'})
export class ApiService {
 private http=inject(HttpClient);
 claims(email?:string):Observable<Claim[]> { return this.http.get<Claim[]>('/api/claims', {params:email?{email}:{}}); }
 create(payload:object):Observable<Claim>{return this.http.post<Claim>('/api/claims',payload);}
 get(id:number):Observable<Claim>{return this.http.get<Claim>(`/api/claims/${id}`);}
 timeline(id:number):Observable<HistoryItem[]>{return this.http.get<HistoryItem[]>(`/api/claims/${id}/timeline`);}
 action(id:number,action:string,payload:object):Observable<Claim>{return this.http.post<Claim>(`/api/claims/${id}/${action}`,payload);}
 dashboard():Observable<Dashboard>{return this.http.get<Dashboard>('/api/dashboard/summary');}
}
