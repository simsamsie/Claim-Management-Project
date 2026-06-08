package com.cts.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PolicyDTO {

	private String policyNo;
	
	private String insuredFirstName;
	
	private String insuredLastName;
	
	private Date dateOfInsurance;
	
	private String emailId;
	
	private String vehicleNo;
	
//	private boolean status;
	private PolicyStatusDTO policyStatusDTO;

	@Override
	public String toString() {
		return "PolicyDTO [policyNo=" + policyNo + ", insuredFirstName=" + insuredFirstName + ", insuredLastName="
				+ insuredLastName + ", dateOfInsurance=" + dateOfInsurance + ", emailId=" + emailId + ", vehicleNo="
				+ vehicleNo + ", policyStatusDTO=" + policyStatusDTO + "]";
	}

//	@Override
//	public String toString() {
//		return "PolicyDTO [policyNo=" + policyNo + ", insuredFirstName=" + insuredFirstName + ", insuredLastName="
//				+ insuredLastName + ", dateOfInsurance=" + dateOfInsurance + ", emailId=" + emailId + ", vehicleNo="
//				+ vehicleNo + ", status=" +  + "]";
//	}
	
	
}
