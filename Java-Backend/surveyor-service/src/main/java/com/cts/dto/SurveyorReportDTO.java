package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SurveyorReportDTO {

	private String claimId;
	
	private String policyNo;
	
	private Integer labourCharges;
	
	private Integer partsCost;
	
	private Integer policyClass;
	
	private Integer depreciationCost;
	
	private Integer totalAmount;

	@Override
	public String toString() {
		return "SurveyorReportDTO [claimId=" + claimId + ", policyNo=" + policyNo + ", labourCharges=" + labourCharges
				+ ", partsCost=" + partsCost + ", policyClass=" + policyClass + ", depreciationCost=" + depreciationCost
				+ ", totalAmount=" + totalAmount + "]";
	}
	
	
}
