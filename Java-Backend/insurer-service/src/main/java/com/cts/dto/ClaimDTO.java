package com.cts.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClaimDTO {

	private String claimId;
	
	private PolicyDTO policyDTO;
	
	private Integer estimatedLoss;
	
	private Date dateOfAccident;
	
	private boolean claimStatus;
	
	private SurveyorDTO surveyorDTO;
	
	private Integer amountApprovedBySurveyor;
	
	private boolean insuranceCompanyApproval;
	
	private boolean withdrawClaim;
	
	private FeesDTO feesDTO;


}

