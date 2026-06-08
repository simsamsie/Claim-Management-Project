import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Claim } from '../models/claim';

const INSURER_API =`http://localhost:8082/api/claims`;

@Injectable({
  providedIn: 'root'
})
export class InsurerBackendService {

  constructor(private httpClient: HttpClient) { }


  public addClaim(claim: Claim){
    return this.httpClient.post<any>(`${INSURER_API}/addclaim`,claim);
  }

  public updateClaim(claim: Claim){
    return this.httpClient.put<any>(`${INSURER_API}`,claim);
  }
}
