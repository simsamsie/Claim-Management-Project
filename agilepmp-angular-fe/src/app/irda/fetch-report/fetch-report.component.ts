import { Component, OnInit } from '@angular/core';
import { ClaimStatus } from 'src/app/models/claim-status';
import { PaymentStatus } from 'src/app/models/payment-status';
import { IrdaBackendService } from '../irda-backend.service';

@Component({
  selector: 'app-fetch-report',
  templateUrl: './fetch-report.component.html',
  styleUrls: ['./fetch-report.component.css']
})
export class FetchReportComponent implements OnInit {

  
  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;
  month!: string;
  year!: number;
  claimStatusList!: ClaimStatus[];
  paymentStatus!: PaymentStatus;

  showTable:boolean = false;

  showClaimStatusTable: boolean = false;

  months: any[] = [
    {"name":"January", "value":"JAN"},
    {"name":"February", "value":"FEB"},
    {"name":"March", "value":"MAR"},  
    {"name":"April", "value":"APR"},
    {"name":"May", "value":"MAY"},
    {"name":"June", "value":"JUN"}, 
    {"name":"July", "value":"JUL"},
    {"name":"August", "value":"AUG"},
    {"name":"September", "value":"SEP"}, 
    {"name":"October", "value":"OCT"},
    {"name":"November", "value":"NOV"},
    {"name":"December", "value":"DEC"}, 
  ];

  years: any[] = [
    {"name":2014},
    {"name":2015},
    {"name":2016},
    {"name":2017},
    {"name":2018},
    {"name":2019},
    {"name":2020},
    {"name":2021},
    {"name":2022},
    {"name":2023}

  ];

  constructor(private irdaService: IrdaBackendService) { }

  ngOnInit(): void {
  }

  getData(reportType : string){
    console.log("reportType: "+reportType);

    this.showTable = true;

    if(reportType == "claim"){

      this.irdaService.getClaimStatus(this.month, this.year).subscribe(
        data => {
         
          this.successShowAlert = true;
          this.claimStatusList = data;
          this.showClaimStatusTable = true;
          console.log("this.claimStatusList: "+this.claimStatusList);
          this.message = "Successfully Fetched Claim Status Report";
      
      },
        error => console.log('oops', error)
      );
    }else{
      this.irdaService.getPaymentStatus(this.month, this.year).subscribe(
        data => {
          this.successShowAlert = true;
          this.paymentStatus = data;
          this.showClaimStatusTable = false;
          console.log("this.paymentStatus: "+this.paymentStatus);
          this.message = "Successfully Fetched Payment Status Report";
      
      },
        error => console.log('oops', error)
      );
    }
  }

}
