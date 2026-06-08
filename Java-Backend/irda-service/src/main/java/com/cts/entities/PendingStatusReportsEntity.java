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
@Table(name="pending_status_reports")
public class PendingStatusReportsEntity {


	@Id
	@Column
	private String reportId;
	
	@Column
	private String stage;
	
	@Column
	private Integer count;
	
	@Column
	private String month;
	
	@Column
	private Integer year;
}
