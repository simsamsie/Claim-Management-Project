import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Claim } from 'src/app/models/claim';
import { Survey } from 'src/app/models/survey';
import { InsuranceCompanyBackendService } from '../insurance-company-backend.service';

@Component({
  selector: 'app-claim-update',
  templateUrl: './claim-update.component.html',
  styleUrls: ['./claim-update.component.css']
})
export class ClaimUpdateComponent implements OnInit {
  form!: FormGroup;
  claimList!: Claim[];
  showTable:boolean = false;

  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;
  id!: string;
  claimDetail! : Claim;
  claimFound: boolean = false;

  surveyList!: Survey[];

  isDisabled: boolean = false;

  showInsuranceApproval: boolean = false;

  claimsStatusList : any[] = [
    {"name": "OPEN", "value": true},
    {"name":  "CLOSED", "value": false}
  ];

  insApprovalList : any[] = [
    {"name": "APPROVE", "value": true},
    {"name":  "DENY", "value": false}
  ];

  constructor(private insuranceCompanyService: InsuranceCompanyBackendService,
    private route: ActivatedRoute,
    private formBuilder: FormBuilder) { }

  ngOnInit(): void {

    this.getClaimList();

    this.form = this.formBuilder.group({
      claimId: [''],
      policyDTO: this.formBuilder.group({
        policyNo:['']
      }),
      estimatedLoss: [''],
      dateOfAccident: [''],
      claimStatus:[''],
      amountApprovedBySurveyor:[''],
      surveyorDTO : this.formBuilder.group({
        surveyorId:['']
      }),
      insuranceCompanyApproval:[''],
      withdrawClaim:[''],
      feesDTO: this.formBuilder.group({
        feeId:['']
      }),
    });

    
    this.id = this.route.snapshot.params['id'];

    this.form.get('claimStatus')!.valueChanges.subscribe(
      (value) => {
        console.log("val: "+value);
        if(!value){
          this.isDisabled = true;
        }
      }
    );
    
   
  }

  getClaimList(){

    this.insuranceCompanyService.getClaimList().subscribe(
      data => {
        this.showTable =true;
       
        this.successShowAlert = true;
        this.claimList = data;
        console.log("this.claimList: "+this.claimList);
        this.message = "Successfully Fetched Claim List";

        this.claimList.forEach((cl) =>{
          if(cl.claimId == this.id){
            this.claimFound = true;

            if(cl.amountApprovedBySurveyor && cl.amountApprovedBySurveyor >0){
              this.showInsuranceApproval = true;
            }
  
            this.form.patchValue({
              claimId: cl.claimId,
              estimatedLoss: cl.estimatedLoss,
              dateOfAccident: cl.dateOfAccident,
              policyDTO: {
                policyNo : cl.policyDTO.policyNo
              }, 
              claimStatus:cl.claimStatus,
              amountApprovedBySurveyor: cl.amountApprovedBySurveyor,
              insuranceCompanyApproval: cl.insuranceCompanyApproval,
              withdrawClaim: cl.withdrawClaim,
              feesDTO :{
                feeId : cl.feesDTO?.feeId
              }
            });

            this.insuranceCompanyService.getSurveyListByEstimateLimit(cl.estimatedLoss).subscribe(
              data => {
                
                this.surveyList = data;

                this.surveyList.forEach(sl =>{
                  if(cl.surveyorDTO && cl.surveyorDTO.surveyorId == sl.surveyorId){
                    this.form.patchValue({
                      surveyorDTO: {
                        surveyorId : sl.surveyorId
                      }, 
                    });
                  }
                });

                console.log("this.surveyList: "+this.surveyList);
            },
              error => console.log('oops', error)
            );
  
  
          }
      });

      if(this.claimFound){
        this.successShowAlert = true;
        this.message =" Found Claim Details";
      }else{
        this.errorShowAlert = false;
        this.message =" Please enter valid Claim Details";
      }
    
    },
      error => console.log('oops', error)
    );
  }

  onSubmit(){
    console.log("update Claim");


    const payload = {...this.claimDetail, ...this.form.value};
    this.insuranceCompanyService.updateCLaim(payload).subscribe(
      data => {console.log('success', data);
      if(data.status == "200"){
        this.successShowAlert = true;
        this.message = "Successfully Updated Claim. Claim Id: "+data.message;
      }else{
        this.errorShowAlert = true;
        this.message = " "+data.message;
      }
    },
      error => console.log('oops', error)
    );
  }

}
