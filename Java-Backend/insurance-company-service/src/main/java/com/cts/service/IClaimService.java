package com.cts.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.dto.ClaimDetailsDTO;
import com.cts.dto.ClaimPaymentReportDTO;
import com.cts.dto.ClaimReportDTO;
import com.cts.dto.FeesDTO;
import com.cts.dto.SurveyorDTO;
import com.cts.entities.ClaimDetailsEntity;
import com.cts.exceptions.MaximumClaimLimitReachedException;

@Service
public interface IClaimService {
	
//	List<ClaimDetailsDTO> findAllByClaimStatus(boolean claimStatus);
	
	ClaimDetailsDTO createClaim(ClaimDetailsDTO claimDetailsDTO)throws MaximumClaimLimitReachedException;
	
	void updateClaim( String claimId, ClaimDetailsDTO claimDetailsDTO);
	
	void updateClaimAndClaimAmt(String claimId, Integer claimAmt);
	
//	ClaimDetailsDTO updateClaimStatus(String claimId, Integer statusId);
	
	List<ClaimReportDTO> getClaimReport(String month, Integer year);
	
	ClaimPaymentReportDTO getPaymentReport(String month, Integer year);

	List<SurveyorDTO> getSurveyorsByEstimatedLoss(Integer estimatedLoss);

	FeesDTO releaseSurveyorFees(String claimId);

//	List<ClaimDetailsDTO> findAllByClaimStatusIdNotIn(Integer statusId);

//	List<ClaimDetailsDTO> getAllOpenClaims(Integer statusId);
	List<ClaimDetailsDTO> getAllOpenClaims();

	ClaimDetailsDTO updateClaimStatus(String claimId, Integer statusId);
}
