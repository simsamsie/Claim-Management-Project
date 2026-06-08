import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder } from '@angular/forms';
import { InsuranceCompanyBackendService } from 'src/app/insurance-company/insurance-company-backend.service';
import { Claim } from 'src/app/models/claim';
import { InsurerBackendService } from '../insurer-backend.service';

@Component({
  selector: 'app-update-claim',
  templateUrl: './update-claim.component.html',
  styleUrls: ['./update-claim.component.css']
})
export class UpdateClaimComponent implements OnInit {

  claimList!: Claim[];

  claimId!: string;

  claimStatus!:boolean;

  apprAmount!:number;


  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;
  form!: FormGroup;
  claimDetail!: Claim;

  claimFound : boolean = false;

  constructor(private insuranceCompanyService: InsuranceCompanyBackendService,
    private insurerService: InsurerBackendService,
    private formBuilder: FormBuilder) { }

  ngOnInit(): void {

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
    
    this.getClaimList();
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

  viewClaimDetails(){

    this.claimList.forEach((cl) => {
      if(cl.claimId == this.claimId){
        this.claimFound = true;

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
          },
          surveyorDTO: {
            surveyorId : cl.surveyorDTO?.surveyorId
          }, 
        });

        this.apprAmount = cl.amountApprovedBySurveyor;
      }
    });

    if(this.claimFound){
      this.successShowAlert = true;
      this.message = "Claim details Found";
    }else{
      this.errorShowAlert=true;
      this.message = "Please enter Valid Claim Details";
    }

  }

  acceptWithdrawClaim(acceptWithdrawClaim : boolean){

    this.form.patchValue({
      withdrawClaim: acceptWithdrawClaim
    });

    const payload = {...this.claimDetail, ...this.form.value};

    this.insurerService.updateClaim(payload).subscribe(
      data => {
        this.successShowAlert = true;
        this.message = "Successfully Updated";
    },
      error => console.log('oops', error)
    );

  }

}
