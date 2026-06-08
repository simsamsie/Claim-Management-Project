import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Claim } from 'src/app/models/claim';
import { InsurerBackendService } from '../insurer-backend.service';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-add-claim',
  templateUrl: './add-claim.component.html',
  styleUrls: ['./add-claim.component.css']
})
export class AddClaimComponent implements OnInit {

  form!: FormGroup;
  claim!: Claim;
  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;

  constructor(private formBuilder: FormBuilder,
    private insurerService: InsurerBackendService) { }

  ngOnInit(): void {

    this.form = this.formBuilder.group({
      policyDTO: this.formBuilder.group({
        policyNo:['']
      }),
      estimatedLoss: [''],
      dateOfAccident: [''],
    });

  }


  onSubmit() {
    console.log("form for submission ");
   
    const payload = {...this.claim, ...this.form.value};
    this.insurerService.addClaim(payload).subscribe(
      data => {console.log('success', data);
      if(data.status == "200"){
        this.successShowAlert = true;
        this.message = "Successfully Created Claim. Claim Id: "+data.message;
      }else{
        this.errorShowAlert = true;
        this.message = " "+data.message;
      }
    },
      error => console.log('oops', error)
    );
}

}
