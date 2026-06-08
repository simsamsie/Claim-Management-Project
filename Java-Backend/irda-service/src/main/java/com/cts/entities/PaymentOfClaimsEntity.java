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
@Table(name="payment_of_claims")
public class PaymentOfClaimsEntity {
	
	@Id
	@Column
	private String reportId;
	
	@Column
	private Integer payment;
	
	@Column
	private String month;
	
	@Column
	private Integer year;

}
