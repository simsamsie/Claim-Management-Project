package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.entities.SurveyorEntity;
import com.cts.repository.SurveyorRepository;

@Component
public class SurveyorService implements ISurveyorService{

	@Autowired
	private SurveyorRepository surveyorRepository;
	
	@Override
	public List<SurveyorEntity> findAllByEstimateLimitGreaterThan(Integer estimatedLoss) {
		return surveyorRepository.findAllByEstimateLimitGreaterThan(estimatedLoss);
	}
}
