package com.cts.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SurveyorDTO {

	private Integer surveyorId;
	
	private String firstName;
	
	private String lastName;
	
	private Integer estimateLimit;
	
}
