package com.cts.service;

import org.springframework.stereotype.Service;

import com.cts.dto.SurveyorFeesDTO;

@Service
public interface IFeesService {
	
	SurveyorFeesDTO updateSurveyorFees(String claimId);

}
