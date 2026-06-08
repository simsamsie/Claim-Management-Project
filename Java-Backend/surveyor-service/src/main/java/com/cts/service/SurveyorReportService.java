package com.cts.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.dto.SurveyorReportDTO;
import com.cts.entities.SurveyorReportEntity;
import com.cts.proxy.InsuranceCompanyProxy;
import com.cts.repository.SurveyorReportRepository;


@Component
public class SurveyorReportService implements ISurveyorReportService{
	
	@Autowired
	SurveyorReportRepository surveyorReportRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	InsuranceCompanyProxy insuranceCompanyProxy;

	@Override
	public String addSurveyReport(SurveyorReportDTO surveyorReportDTO) {
		String message = null;
		
		Optional<SurveyorReportEntity>  optionalSurvey = surveyorReportRepository.findById(surveyorReportDTO.getClaimId());
		
		if(optionalSurvey.isPresent()) {
			message = "Survey Report already exists";
		}else {
			
			SurveyorReportEntity surveyorReportEntity = 
					modelMapper.map(surveyorReportDTO, SurveyorReportEntity.class);
			
			surveyorReportEntity.setTotalAmount(surveyorReportDTO.getLabourCharges()+
					surveyorReportDTO.getDepreciationCost()+
					surveyorReportDTO.getPartsCost()-
					surveyorReportDTO.getPolicyClass());
			
			surveyorReportRepository.save(surveyorReportEntity);
			
			insuranceCompanyProxy.claimUpdateTotalAmount(surveyorReportEntity.getClaimId(),
					surveyorReportEntity.getTotalAmount());
			
			message = surveyorReportDTO.getClaimId();
		}
		
		
		return message;
	}

	@Override
	public SurveyorReportDTO getSurveyReport(String claimId) {
		
		SurveyorReportDTO surveyorReportDTO = new SurveyorReportDTO();
		Optional<SurveyorReportEntity>  optionalSurvey = 
				surveyorReportRepository.findById(claimId);
		
		if(optionalSurvey.isPresent()) {
			surveyorReportDTO = modelMapper.map(optionalSurvey.get(), SurveyorReportDTO.class);
		}
		return surveyorReportDTO;
	}

	@Override
	public String updateSurveyReport(SurveyorReportDTO surveyorReportDTO) {

		String message = null;
		
		Optional<SurveyorReportEntity>  optionalSurvey = surveyorReportRepository.findById(surveyorReportDTO.getClaimId());
		
		if(optionalSurvey.isPresent()) {
			SurveyorReportEntity surveyorReportEntity = optionalSurvey.get();
			
			surveyorReportEntity.setDepreciationCost(surveyorReportDTO.getDepreciationCost());
			surveyorReportEntity.setLabourCharges(surveyorReportDTO.getLabourCharges());
			surveyorReportEntity.setPartsCost(surveyorReportDTO.getPartsCost());
			surveyorReportEntity.setPolicyClass(surveyorReportDTO.getPolicyClass());
			surveyorReportEntity.setTotalAmount(surveyorReportDTO.getDepreciationCost()+
					surveyorReportDTO.getLabourCharges()+
					surveyorReportDTO.getPartsCost()-
					surveyorReportDTO.getPolicyClass());
			
			surveyorReportRepository.save(surveyorReportEntity);
			
			insuranceCompanyProxy.claimUpdateTotalAmount(surveyorReportEntity.getClaimId(),
					surveyorReportEntity.getTotalAmount());
			
			message = "Successfully Updated";
			
		}else {
			message = "Survey Report not exists";
		}
		
		
		return message;
	
	}

}
