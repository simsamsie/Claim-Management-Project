import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { InsuranceCompanyBackendService } from 'src/app/insurance-company/insurance-company-backend.service';
import { Claim } from 'src/app/models/claim';
import { SurveyReport } from 'src/app/models/survey-report';
import { SurveyorBackendService } from '../surveyor-backend.service';

@Component({
  selector: 'app-view-update-survey',
  templateUrl: './view-update-survey.component.html',
  styleUrls: ['./view-update-survey.component.css']
})
export class ViewUpdateSurveyComponent implements OnInit {

  
  claimList!: Claim[];

  form!: FormGroup;

  claimIdInp!: string;

  surveyObj!: SurveyReport;

  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;

  totalAmountCal!:number;

  constructor(private insuranceCompanyService: InsuranceCompanyBackendService,
    private surveyService: SurveyorBackendService,
    private formBuilder: FormBuilder) { }

  ngOnInit(): void {

    this.getClaimList();

    this.form = this.formBuilder.group({
      claimId: [''],
      policyNo: [''],
      labourCharges: [''],
      
      partsCost:[''],
      policyClass: [''],
      depreciationCost: [''],
      totalAmount: ['']
    });
  }


  getClaimList(){

    this.insuranceCompanyService.getClaimList().subscribe(
      data => {
        this.claimList = data;
        console.log("this.claimList: "+this.claimList);
    
    },
      error => console.log('oops', error)
    );
  }

  viewSurveyReportDetails(){

    
    this.surveyService.getSurveyReport(this.claimIdInp).subscribe(
      data => {console.log('success', data);
      if(data.claimId){
        this.successShowAlert = true;
        this.message = "Successfully Found Survey Report for Claim Id: "+this.claimIdInp;
        this.surveyObj = data;
        this.form.patchValue({
          claimId: data.claimId,
          policyNo: data.policyNo,
          labourCharges: data.labourCharges,
          
          partsCost:data.partsCost,
          policyClass: data.policyClass,
          depreciationCost: data.depreciationCost,
          totalAmount: data.totalAmount
        });

      }else{
        this.errorShowAlert = true;
        this.message = " No survey Report found for Claim  Id "+data.message;
      }
    },
      error => console.log('oops', error)
    );

  }


  
  onSubmit(){

    console.log("form for submission ");
    const payload = {...this.surveyObj, ...this.form.value};

   
   

    this.claimList.forEach((cl) => {
      if(cl.claimId == this.form.get('claimId')?.value){


        console.log("cl.claimId: "+cl.claimId);
        

        if(!cl.claimStatus){
          this.message = 'Claim is Closed.Try other Claim';
          this.errorShowAlert = true;
          return;
        }

        if(cl.withdrawClaim){
          this.message = 'Claim is Withdrawn.Try other Claim';
          this.errorShowAlert = true;
          return;
        }
        
        if(!cl.surveyorDTO){
          this.message = `Please assign surveyor for Claim ID: ${cl.claimId} before report creation.`;
          this.errorShowAlert = true;
          return;
        }

        console.log("cl.policyDTO.policyNo: "+cl.policyDTO.policyNo);

        console.log("this.form.get('policyNo')?.value: "+this.form.get('policyNo')?.value);

        if(cl.policyDTO.policyNo != this.form.get('policyNo')?.value){
          this.message = 'Please enter Valid Policy No for the claim.';
          this.errorShowAlert = true;
          return;
        }

        if(!(this.form.get('labourCharges')?.value > 0)){
          this.message = 'Please enter value greater than 0 for Labour Charges';
          this.errorShowAlert = true;
          return;
        }

        if(!(this.form.get('partsCost')?.value > 0)){
          this.message = 'Please enter value greater than 0 for Parts Cost';
          this.errorShowAlert = true;
          return;
        }

        if(!(this.form.get('policyClass')?.value> 0)){
          this.message = 'Please enter value greater than 0 for Policy Class';
          this.errorShowAlert = true;
          return;
        }

        if(this.form.get('labourCharges')?.value >  this.form.get('partsCost')?.value){
          this.message = 'Labour Charges cannot be greater than Parts Cost.';
          this.errorShowAlert = true;
          return;
        } 

        this.totalAmountCal= Number(this.form.get('labourCharges')?.value) + 
        Number(this.form.get('partsCost')?.value )+
       Number(this.form.get('depreciationCost')?.value )-Number(this.form.get('policyClass')?.value);


        
        if(this.totalAmountCal > cl.estimatedLoss){
          this.message = `Approved Amount cannot be greater than Estimated Loss of ${cl.estimatedLoss}`;
          this.errorShowAlert = true;
          return;
        }

        this.errorShowAlert = false;
        

      }else{
        this.message = 'Claim is Closed/Withdrawn/Invalid.Try other Claim';
          this.errorShowAlert = true;
          return;
      }
    });


    if(!this.errorShowAlert){
        this.surveyService.updateSurveyReport(payload).subscribe(
          data => {console.log('success', data);
          if(data.status == "200"){
            this.successShowAlert = true;
            this.message = "Successfully Updated Survey Report for Claim ID: "+data.message;
          }else{
            this.errorShowAlert = true;
            this.message = " "+data.message;
          }
        },
          error => console.log('oops', error)
        );
      }

  }
}
