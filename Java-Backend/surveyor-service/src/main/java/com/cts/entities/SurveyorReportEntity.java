package com.cts.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="surveyor_report")
public class SurveyorReportEntity {
	
	@Id
    @Column(name = "claim_id")
    private String claimId;
	
	@Column(name = "policy_no")
	private String policyNo;
	
	@Column
	private Integer labourCharges;
	
	@Column
	private Integer partsCost;
	
	@Column
	private Integer policyClass;
	
	@Column
	private Integer depreciationCost;
	
	@Column
	private Integer totalAmount;
	
	

}
