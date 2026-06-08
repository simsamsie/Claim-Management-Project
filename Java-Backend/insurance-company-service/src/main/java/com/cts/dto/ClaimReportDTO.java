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
public class ClaimReportDTO {
	
	private String stage;
	private Integer count;
	private String month;
	private Integer year;

}
