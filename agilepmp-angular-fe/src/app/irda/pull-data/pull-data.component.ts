import { Component, OnInit } from '@angular/core';
import { IrdaBackendService } from '../irda-backend.service';

@Component({
  selector: 'app-pull-data',
  templateUrl: './pull-data.component.html',
  styleUrls: ['./pull-data.component.css']
})
export class PullDataComponent implements OnInit {

  successShowAlert:boolean = false;
  errorShowAlert: boolean = false;
  message! : string;
  month!: string;
  year!: number;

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

  pullData(pullDataType : string){

    console.log("pullDataType: "+pullDataType);

    if(pullDataType == "claim"){

      this.irdaService.pullClaimStatus(this.month, this.year).subscribe(
        data => {
          this.successShowAlert = true;
          this.message = "Successfully Pulled Claim Status";
      
      },
        error => console.log('oops', error)
      );
    }else{
      this.irdaService.pullPaymentStatus(this.month, this.year).subscribe(
        data => {
          this.successShowAlert = true;
          this.message = "Successfully Pulled Payment Status";
      
      },
        error => console.log('oops', error)
      );
    }
  }

}
