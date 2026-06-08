package com.cts.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.dto.SurveyorFeesDTO;
import com.cts.entities.ClaimDetailsEntity;
import com.cts.entities.FeesEntity;
import com.cts.repository.ClaimDetailsRepository;
import com.cts.repository.FeesRepository;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class FeesService implements IFeesService{


	@Autowired
	private FeesRepository feesRepository;
	
	@Autowired
	private ClaimDetailsRepository claimDetailsRepository;
	
	
	@Override
	public SurveyorFeesDTO updateSurveyorFees(String claimId) {

		ClaimDetailsEntity claimDetailsEntity = null;
		
		SurveyorFeesDTO surveyorFeesDTO = null;
		
		Optional<ClaimDetailsEntity> optionalClaimDetailsEntity=
				claimDetailsRepository.findById(claimId);
		
		if(optionalClaimDetailsEntity.isPresent()) {
			surveyorFeesDTO = new SurveyorFeesDTO();
			claimDetailsEntity = optionalClaimDetailsEntity.get();
			
			Integer estimateLimit = claimDetailsEntity.getSurveyorEntity().getEstimateLimit();
			
			FeesEntity feesEntity = feesRepository.findByEstimateStartLimitLessThanEqualAndEstimateEndLimitGreaterThanEqual(estimateLimit, estimateLimit);
			log.info("feesEntity: "+feesEntity);
			claimDetailsEntity.setFeesEntity(feesEntity);
			
			claimDetailsRepository.save(claimDetailsEntity);
			
			surveyorFeesDTO.setClaimId(claimId);
			surveyorFeesDTO.setFees(feesEntity.getFees());
		}
		
		return surveyorFeesDTO;
		
	}

}
