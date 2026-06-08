package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeesDTO {

	private Integer feeId;
	
	private Integer estimateStartLimit;
	
	private Integer estimateEndLimit;
	
	private Integer fees;
}
