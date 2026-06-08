package com.cts.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
public class ClaimDetailsDTO {
	
	private String claimId;
	
	private PolicyDTO policyDTO;
	
	private Integer estimatedLoss;
	
	private Date dateOfAccident;
	
//	private boolean claimStatus;
	private ClaimStatusDTO claimStatusDTO;
	
	private SurveyorDTO surveyorDTO;
	
	private Integer amountApprovedBySurveyor;
	
	private boolean insuranceCompanyApproval;
	
	private boolean withdrawClaim;
	
	private FeesDTO feesDTO;

	
	public ClaimStatusDTO getClaimStatusDTO() {
		return claimStatusDTO;
	}

	public void setClaimStatusDTO(ClaimStatusDTO claimStatusDTO) {
		this.claimStatusDTO = claimStatusDTO;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public PolicyDTO getPolicyDTO() {
		return policyDTO;
	}

	public void setPolicyDTO(PolicyDTO policyDTO) {
		this.policyDTO = policyDTO;
	}

	public Integer getEstimatedLoss() {
		return estimatedLoss;
	}

	public void setEstimatedLoss(Integer estimatedLoss) {
		this.estimatedLoss = estimatedLoss;
	}

	public Date getDateOfAccident() {
		return dateOfAccident;
	}

	public void setDateOfAccident(Date dateOfAccident) {
		this.dateOfAccident = dateOfAccident;
	}

//	public boolean isClaimStatus() {
//		return claimStatus;
//	}
//
//	public void setClaimStatus(boolean claimStatus) {
//		this.claimStatus = claimStatus;
//	}

	public SurveyorDTO getSurveyorDTO() {
		return surveyorDTO;
	}

	public void setSurveyorDTO(SurveyorDTO surveyorDTO) {
		this.surveyorDTO = surveyorDTO;
	}

	public Integer getAmountApprovedBySurveyor() {
		return amountApprovedBySurveyor;
	}

	public void setAmountApprovedBySurveyor(Integer amountApprovedBySurveyor) {
		this.amountApprovedBySurveyor = amountApprovedBySurveyor;
	}

	public boolean isInsuranceCompanyApproval() {
		return insuranceCompanyApproval;
	}

	public void setInsuranceCompanyApproval(boolean insuranceCompanyApproval) {
		this.insuranceCompanyApproval = insuranceCompanyApproval;
	}

	public boolean isWithdrawClaim() {
		return withdrawClaim;
	}

	public void setWithdrawClaim(boolean withdrawClaim) {
		this.withdrawClaim = withdrawClaim;
	}

	public FeesDTO getFeesDTO() {
		return feesDTO;
	}

	public void setFeesDTO(FeesDTO feesDTO) {
		this.feesDTO = feesDTO;
	}

	public ClaimDetailsDTO(String claimId, PolicyDTO policyDTO, Integer estimatedLoss, Date dateOfAccident,
			ClaimStatusDTO claimStatusDTO, SurveyorDTO surveyorDTO, Integer amountApprovedBySurveyor,
			boolean insuranceCompanyApproval, boolean withdrawClaim, FeesDTO feesDTO) {
		super();
		this.claimId = claimId;
		this.policyDTO = policyDTO;
		this.estimatedLoss = estimatedLoss;
		this.dateOfAccident = dateOfAccident;
		this.claimStatusDTO = claimStatusDTO;
		this.surveyorDTO = surveyorDTO;
		this.amountApprovedBySurveyor = amountApprovedBySurveyor;
		this.insuranceCompanyApproval = insuranceCompanyApproval;
		this.withdrawClaim = withdrawClaim;
		this.feesDTO = feesDTO;
	}

	public ClaimDetailsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "ClaimDetailsDTO [claimId=" + claimId + ", policyDTO=" + policyDTO + ", estimatedLoss=" + estimatedLoss
				+ ", dateOfAccident=" + dateOfAccident + ", claimStatusDTO=" + claimStatusDTO + ", surveyorDTO="
				+ surveyorDTO + ", amountApprovedBySurveyor=" + amountApprovedBySurveyor + ", insuranceCompanyApproval="
				+ insuranceCompanyApproval + ", withdrawClaim=" + withdrawClaim + ", feesDTO=" + feesDTO + "]";
	}

//	@Override
//	public String toString() {
//		return "ClaimDetailsDTO [claimId=" + claimId + ", policyDTO=" + policyDTO + ", estimatedLoss=" + estimatedLoss
//				+ ", dateOfAccident=" + dateOfAccident + ", claimStatus=" + claimStatusDTO + ", surveyorDTO=" + surveyorDTO
//				+ ", amountApprovedBySurveyor=" + amountApprovedBySurveyor + ", insuranceCompanyApproval="
//				+ insuranceCompanyApproval + ", withdrawClaim=" + withdrawClaim + ", feesDTO=" + feesDTO + "]";
//	}
	
	


}
