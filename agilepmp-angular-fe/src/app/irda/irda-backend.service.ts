import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ClaimStatus } from '../models/claim-status';
import { PaymentStatus } from '../models/payment-status';

const IRDA_API =`http://localhost:8083/irda`;

@Injectable({
  providedIn: 'root'
})
export class IrdaBackendService {

  constructor(private httpClient: HttpClient) { }

  public pullClaimStatus(month: String, year: number){
    return this.httpClient.get(`${IRDA_API}/claimStatus/pull/${month}/${year}`);
  }


  public pullPaymentStatus(month: String, year: number){
    return this.httpClient.get(`${IRDA_API}/paymentStatus/pull/${month}/${year}`);
  }

  public getClaimStatus(month: String, year: number){
    return this.httpClient.get<ClaimStatus[]>(`${IRDA_API}/claimStatus/report/${month}/${year}`);
  }

  public getPaymentStatus(month: String, year: number){
    return this.httpClient.get<PaymentStatus>(`${IRDA_API}/paymentStatus/report/${month}/${year}`);
  }

}
