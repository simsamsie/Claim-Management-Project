import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ClaimListComponent } from './insurance-company/claim-list/claim-list.component';
import { ClaimUpdateComponent } from './insurance-company/claim-update/claim-update.component';
import { SurveyorFeesComponent } from './insurance-company/surveyor-fees/surveyor-fees.component';
import { AddClaimComponent } from './insurer/add-claim/add-claim.component';
import { UpdateClaimComponent } from './insurer/update-claim/update-claim.component';
import { FetchReportComponent } from './irda/fetch-report/fetch-report.component';
import { PullDataComponent } from './irda/pull-data/pull-data.component';
import { NewSurveyComponent } from './surveyor/new-survey/new-survey.component';
import { ViewUpdateSurveyComponent } from './surveyor/view-update-survey/view-update-survey.component';
import { HomeComponent } from './home/home.component';

const routes: Routes = [
    {path : 'insurer/add-claim', component: AddClaimComponent},
    {path : 'insurer/accept-withdraw-claim', component: UpdateClaimComponent},
    {path : 'irda/pull-data', component: PullDataComponent},
    {path : 'irda/fetch-report', component: FetchReportComponent},
    {path : 'insurance-company/claim-list', component: ClaimListComponent},
    {path : 'insurance-company/edit-claim/:id', component: ClaimUpdateComponent},
    {path : 'insurance-company/release-fees/:id', component : SurveyorFeesComponent},
    {path : 'survey-report/new', component : NewSurveyComponent},
    {path : 'survey-report/update', component : ViewUpdateSurveyComponent},
    {path : '**', component : HomeComponent},


];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
