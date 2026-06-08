import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { InsuranceCompanyBackendService } from '../insurance-company-backend.service';

@Component({
  selector: 'app-surveyor-fees',
  templateUrl: './surveyor-fees.component.html',
  styleUrls: ['./surveyor-fees.component.css']
})
export class SurveyorFeesComponent implements OnInit {

  id!: string;
  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;

  constructor(private insuranceCompanyService: InsuranceCompanyBackendService,
    private route: ActivatedRoute) { }

  ngOnInit(): void {

    this.id = this.route.snapshot.params['id'];
  }

  releaseFees(){

    this.insuranceCompanyService.releaseSurveyorFees(this.id).subscribe(
      data => {
        this.successShowAlert = true;
        this.message = "Successfully Released Fees for Claim Id: "+this.id;
    
    },
      error => console.log('oops', error)
    );
  }

}
