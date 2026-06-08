import { Injectable } from '@angular/core';
import { SurveyReport } from '../models/survey-report';
import { HttpClient } from '@angular/common/http';


const SURVEYOR_API =`http://localhost:8084/api/surveyors`;

@Injectable({
  providedIn: 'root'
})
export class SurveyorBackendService {

  constructor(private httpClient: HttpClient) { }

  public addSurveyReport(surveyorReport: SurveyReport){
    return this.httpClient.post<any>(`${SURVEYOR_API}/new`,surveyorReport);
  }

  public updateSurveyReport(surveyorReport: SurveyReport){
    return this.httpClient.put<any>(`${SURVEYOR_API}`,surveyorReport);
  }

  public getSurveyReport(claimId: string){
    return this.httpClient.get<any>(`${SURVEYOR_API}/${claimId}`);
  }

}
