import { Fee } from "./fee";
import { Policy } from "./policy";
import { Survey } from "./survey";

export interface Claim {
     claimId: string;
     policyDTO: Policy;
     estimatedLoss: number;
     dateOfAccident: Date;
     claimStatus: boolean;
     surveyorDTO: Survey;
     amountApprovedBySurveyor : number;
     insuranceCompanyApproval : boolean;
     withdrawClaim : boolean;
     feesDTO: Fee

}
