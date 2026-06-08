package com.cts.service;

import org.springframework.stereotype.Service;

import com.cts.dto.SurveyorReportDTO;

@Service
public interface ISurveyorReportService {
	
	String addSurveyReport(SurveyorReportDTO surveyorReportDTO);
	
	SurveyorReportDTO getSurveyReport(String claimId);
	
	String updateSurveyReport( SurveyorReportDTO surveyorReportDTO);

}
