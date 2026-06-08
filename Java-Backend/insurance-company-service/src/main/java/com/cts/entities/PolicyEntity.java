package com.cts.entities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="policy")
public class PolicyEntity {

	@Id
	@Column(name = "policy_no")
	private String policyNo;
	
	@Column
	private String insuredFirstName;
	
	@Column
	private String insuredLastName;
	
	@Column
	private Date dateOfInsurance;
	
	@Column
	private String emailId;
	
	@Column
	private String vehicleNo;
	
	@Column(name = "status_id")
	private Integer statusId;
	
	@ManyToOne
	@JoinColumn(name = "status_id")
	private PolicyStatusEntity policyStatus;
	
}
