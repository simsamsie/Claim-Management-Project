package com.cts.entities;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
@Entity
@Table(name="claim_details")
public class ClaimDetailsEntity {

	@Id
	@Column
	private String claimId;
	@Column
	private Integer estimatedLoss;
	@Column
	private Date dateOfAccident;
//	@Column
//	private boolean claimStatus;
	
	@Column
	private Integer amountApprovedBySurveyor;
	
	@Column
	private boolean insuranceCompanyApproval;
	
	@Column
	private boolean withdrawClaim;
	
	@ManyToOne
	@JoinColumn(name = "surveyor_id")
	private SurveyorEntity surveyorEntity;
	
	@ManyToOne
	@JoinColumn(name = "surveyor_fees")
	private FeesEntity feesEntity;
	
	@ManyToOne
	@JoinColumn(name="policy_no")
	private PolicyEntity policyEntity;
	
	@ManyToOne
	@JoinColumn(name = "status_id")
	private ClaimStatusEntity claimStatus;

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public PolicyEntity getPolicyEntity() {
		return policyEntity;
	}

	public void setPolicyEntity(PolicyEntity policyEntity) {
		this.policyEntity = policyEntity;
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

	public SurveyorEntity getSurveyorEntity() {
		return surveyorEntity;
	}

	public void setSurveyorEntity(SurveyorEntity surveyorEntity) {
		this.surveyorEntity = surveyorEntity;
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

	public FeesEntity getFeesEntity() {
		return feesEntity;
	}

	public void setFeesEntity(FeesEntity feesEntity) {
		this.feesEntity = feesEntity;
	}

	public ClaimStatusEntity getClaimStatus() {
		return claimStatus;
	}

	public void setClaimStatus(ClaimStatusEntity claimStatus) {
		this.claimStatus = claimStatus;
	}
	
	
	
	
}
