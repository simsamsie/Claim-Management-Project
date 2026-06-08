import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Claim } from '../models/claim';
import { Survey } from '../models/survey';

const INSURANCE_COMPANY_API =`http://localhost:8080/api`;

@Injectable({
  providedIn: 'root'
})
export class InsuranceCompanyBackendService {

  constructor(private httpClient: HttpClient) { }

  public getClaimList(){
    return this.httpClient.get<Claim[]>(`${INSURANCE_COMPANY_API}/claims`);
  }

  public getSurveyListByEstimateLimit(estimatedLoss: number){
    return this.httpClient.get<Survey[]>(`${INSURANCE_COMPANY_API}/surveyors/${estimatedLoss}`);
  }

  public updateCLaim(claimDto: Claim){
    return this.httpClient.put<any>(`${INSURANCE_COMPANY_API}/claims/update`, claimDto);
  }

  public releaseSurveyorFees(claimId: string){
    return this.httpClient.get(`${INSURANCE_COMPANY_API}/surveyorfees/${claimId}`);
  }
}
