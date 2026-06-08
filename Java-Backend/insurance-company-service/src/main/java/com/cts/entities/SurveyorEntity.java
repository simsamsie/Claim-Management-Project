package com.cts.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="surveyor")
public class SurveyorEntity {

	@Id
	@Column
	private Integer surveyorId;
	
	@Column
	private String firstName;
	
	@Column
	private String lastName;
	
	@Column
	private Integer estimateLimit;
	
}
