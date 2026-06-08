package com.cts.entities;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="fees")
public class FeesEntity {
	
	@Id
	@Column
	private Integer feeId;
	
	@Column
	private Integer estimateStartLimit;
	
	@Column
	private Integer estimateEndLimit;
	
	@Column
	private Integer fees;
	

}
