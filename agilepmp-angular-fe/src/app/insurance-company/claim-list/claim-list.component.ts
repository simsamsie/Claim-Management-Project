import { Component, OnInit } from '@angular/core';
import { Claim } from 'src/app/models/claim';
import { InsuranceCompanyBackendService } from '../insurance-company-backend.service';

@Component({
  selector: 'app-claim-list',
  templateUrl: './claim-list.component.html',
  styleUrls: ['./claim-list.component.css']
})
export class ClaimListComponent implements OnInit {

  claimList!: Claim[];
  showTable:boolean = false;

  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;

  constructor(private insuranceCompanyService: InsuranceCompanyBackendService) { }

  ngOnInit(): void {
  }

  getClaimList(){

    this.insuranceCompanyService.getClaimList().subscribe(
      data => {
        this.showTable =true;
       
        this.successShowAlert = true;
        this.claimList = data;
        console.log("this.claimList: "+this.claimList);
        this.message = "Successfully Fetched Claim List";
    
    },
      error => console.log('oops', error)
    );
  }

}
