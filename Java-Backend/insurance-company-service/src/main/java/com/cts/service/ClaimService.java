package com.cts.service;

import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.dto.ClaimDetailsDTO;
import com.cts.dto.ClaimPaymentReportDTO;
import com.cts.dto.ClaimReportDTO;
import com.cts.dto.ClaimStatusDTO;
import com.cts.dto.FeesDTO;
import com.cts.dto.PolicyDTO;
import com.cts.dto.SurveyorDTO;
import com.cts.entities.ClaimDetailsEntity;
import com.cts.entities.ClaimStatusEntity;
import com.cts.entities.FeesEntity;
import com.cts.entities.PolicyEntity;
import com.cts.entities.SurveyorEntity;
import com.cts.exceptions.MaximumClaimLimitReachedException;
import com.cts.repository.ClaimDetailsRepository;
import com.cts.repository.ClaimStatusRepo;
import com.cts.repository.FeesRepository;
import com.cts.repository.PolicyRepository;
import com.cts.repository.SurveyorRepository;

@Component
public class ClaimService implements IClaimService {

	private static final Logger log = LoggerFactory.getLogger(ClaimService.class);

	@Autowired
	private ClaimDetailsRepository claimDetailsRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private PolicyRepository policyRepository;

	@Autowired
	private SurveyorRepository surveyorRepository;

	@Autowired
	private FeesRepository feesRepository;

	@Autowired
	private ClaimStatusRepo claimStatusRepository;

//	@Override
//	public ClaimDetailsDTO createClaim(ClaimDetailsDTO claimDetailsDTO) {
//		
//		String policyNo = claimDetailsDTO.getPolicyDTO().getPolicyNo();
//
//
//		String claimId = "CL"
//		        + policyNo.substring(0, 4)
//		        + Year.now().getValue();
//		
//		
//		ClaimDetailsEntity claimDetailsEntity = new ClaimDetailsEntity();
//		
////		String claimId;
//		
//		claimDetailsEntity.setClaimId(claimId);
//		claimDetailsEntity.setPolicyEntity(policyRepository.getById(claimDetailsDTO.getPolicyDTO().getPolicyNo()));
//		claimDetailsEntity.setEstimatedLoss(claimDetailsDTO.getEstimatedLoss());
//		claimDetailsEntity.setClaimStatus(true);
//		claimDetailsEntity.setDateOfAccident(claimDetailsDTO.getDateOfAccident());
//		claimDetailsRepository.save(claimDetailsEntity);
//		
//		claimDetailsDTO.setClaimId(claimId);
//		
//		return claimDetailsDTO;
//	}

	@SuppressWarnings("deprecation")
	@Override
	public ClaimDetailsDTO createClaim(ClaimDetailsDTO claimDetailsDTO) throws MaximumClaimLimitReachedException {

		String policyNo = claimDetailsDTO.getPolicyDTO().getPolicyNo();

		PolicyEntity policyEntity = policyRepository.findById(policyNo)
				.orElseThrow(() -> new RuntimeException("Invalid Policy Id"));

		List<ClaimDetailsEntity> existingClaims = claimDetailsRepository.findByPolicyEntityPolicyNo(policyNo);

		int currentYear = Year.now().getValue();

		for (ClaimDetailsEntity claim : existingClaims) {
			if (claim.getDateOfAccident() != null && claim.getDateOfAccident().getYear() + 1900 == currentYear) {
				throw new MaximumClaimLimitReachedException("Client can make only one claim in a year");
			}
		}

		String claimId = "CL" + policyNo.substring(0, 4) + currentYear;

		ClaimDetailsEntity claimDetailsEntity = new ClaimDetailsEntity();

		claimDetailsEntity.setClaimId(claimId);
		claimDetailsEntity.setPolicyEntity(policyEntity);
		claimDetailsEntity.setEstimatedLoss(claimDetailsDTO.getEstimatedLoss());
		claimDetailsEntity.setDateOfAccident(claimDetailsDTO.getDateOfAccident());
//	    claimDetailsEntity.setClaimStatus(true);
		claimDetailsEntity.setClaimStatus(claimStatusRepository.getById(1)); // NEW
		claimDetailsEntity.setInsuranceCompanyApproval(false);
		claimDetailsEntity.setWithdrawClaim(false);

		ClaimDetailsEntity savedClaim = claimDetailsRepository.save(claimDetailsEntity);

		return convertEntityToDTO(savedClaim);
	}

//	@Override
//	public void updateClaim( String claimId, ClaimDetailsDTO claimDetailsDTO) {
//		
//		Optional<ClaimDetailsEntity> optionalclaimDetailsEntity =
//				claimDetailsRepository.findById(claimId);
//		ClaimDetailsEntity fetchedClaimDetailsEntity = null;
//		if(optionalclaimDetailsEntity.isPresent()) {
//			fetchedClaimDetailsEntity = optionalclaimDetailsEntity.get();
//			
//			
//			fetchedClaimDetailsEntity.setClaimStatus(claimDetailsDTO.isClaimStatus());
//			
//			fetchedClaimDetailsEntity.setInsuranceCompanyApproval(claimDetailsDTO.isInsuranceCompanyApproval());
//			
//			fetchedClaimDetailsEntity.setAmountApprovedBySurveyor(claimDetailsDTO.getAmountApprovedBySurveyor());
//			
//			fetchedClaimDetailsEntity.setWithdrawClaim(claimDetailsDTO.isWithdrawClaim());
//			
//			if(null != claimDetailsDTO.getSurveyorDTO()) {
//				fetchedClaimDetailsEntity.setSurveyorEntity(surveyorRepository.getById(claimDetailsDTO.getSurveyorDTO().getSurveyorId()));
//				
//			}
//			
//			
//			claimDetailsRepository.save(fetchedClaimDetailsEntity);
//		}
//	}

	@Override
	public void updateClaim(String claimId, ClaimDetailsDTO claimDetailsDTO) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		if (claimDetailsDTO.getClaimStatusDTO() != null) {

			ClaimStatusEntity claimStatus = claimStatusRepository
					.findById(claimDetailsDTO.getClaimStatusDTO().getStatusId())
					.orElseThrow(() -> new RuntimeException("Claim status not found"));

			claim.setClaimStatus(claimStatus);

			// Optional: if status is WITHDRAWN, also update old boolean field
			if (claimStatus.getStatusId() == 6) {
				claim.setWithdrawClaim(true);
			}
			claim.setInsuranceCompanyApproval(claimDetailsDTO.isInsuranceCompanyApproval());
			if (claimDetailsDTO.isWithdrawClaim()) {
				claim.setWithdrawClaim(true);

				ClaimStatusEntity withdrawnStatus = claimStatusRepository.findById(6)
						.orElseThrow(() -> new RuntimeException("Withdrawn status not found"));

				claim.setClaimStatus(withdrawnStatus);
			}
//        claim.setWithdrawClaim(claimDetailsDTO.isWithdrawClaim());

			if (claimDetailsDTO.getAmountApprovedBySurveyor() != null) {
				claim.setAmountApprovedBySurveyor(claimDetailsDTO.getAmountApprovedBySurveyor());
			}
//        if (claimDetailsDTO.getAmountApprovedBySurveyor() != null) {
//            claim.setAmountApprovedBySurveyor(claimDetailsDTO.getAmountApprovedBySurveyor());
//        }
//	        if (claimDetailsDTO.getSurveyorDTO() != null) {
//          SurveyorEntity surveyor = surveyorRepository.findById(
//                  claimDetailsDTO.getSurveyorDTO().getSurveyorId())
//                  .orElseThrow(() -> new RuntimeException("Surveyor not found"));
//
//          claim.setSurveyorEntity(surveyor);
//      }
			if (claimDetailsDTO.getSurveyorDTO() != null) {

				SurveyorEntity surveyor = surveyorRepository.findById(claimDetailsDTO.getSurveyorDTO().getSurveyorId())
						.orElseThrow(() -> new RuntimeException("Surveyor not found"));

				claim.setSurveyorEntity(surveyor);

				ClaimStatusEntity assignedStatus = claimStatusRepository.findById(2)
						.orElseThrow(() -> new RuntimeException("Assigned status not found"));

				claim.setClaimStatus(assignedStatus);
				claim.setClaimStatus(assignedStatus);
			}



			claimDetailsRepository.save(claim);
		}
	}

	// NEW ADDED
	public ClaimDetailsDTO allocateSurveyor(String claimId) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		SurveyorEntity surveyor = surveyorRepository
				.findFirstByEstimateLimitGreaterThanEqualOrderByEstimateLimitAsc(claim.getEstimatedLoss());

		if (surveyor == null) {
			throw new RuntimeException("No surveyor available for this estimated loss");
		}

		claim.setSurveyorEntity(surveyor);

		ClaimDetailsEntity savedClaim = claimDetailsRepository.save(claim);

		return convertEntityToDTO(savedClaim);
	}

	public ClaimDetailsDTO calculateSurveyorFees(String claimId) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		FeesEntity fees = feesRepository.findByEstimateStartLimitLessThanEqualAndEstimateEndLimitGreaterThanEqual(
				claim.getEstimatedLoss(), claim.getEstimatedLoss());

		if (fees == null) {
			throw new RuntimeException("Surveyor fees slab not found");
		}

		claim.setFeesEntity(fees);

		ClaimDetailsEntity savedClaim = claimDetailsRepository.save(claim);

		return convertEntityToDTO(savedClaim);
	}

	public ClaimDetailsDTO closeClaim(String claimId) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		if (claim.getAmountApprovedBySurveyor() == null) {
			throw new RuntimeException("Amount approved by surveyor is not available");
		}

		claim.setInsuranceCompanyApproval(true);
//	    claim.setClaimStatus(false);
		claim.setClaimStatus(claimStatusRepository.getById(7)); // CLOSED

		ClaimDetailsEntity savedClaim = claimDetailsRepository.save(claim);

		return convertEntityToDTO(savedClaim);
	}

//	@Override
//	public List<ClaimDetailsDTO> findAllByClaimStatus(boolean claimStatus) {
//		List<ClaimDetailsDTO> claimDetailsDTOList = new ArrayList<ClaimDetailsDTO>();
//		List<ClaimDetailsEntity> claimDetailsEntityList = 
//				claimDetailsRepository.findAllByClaimStatus(claimStatus);
//		claimDetailsEntityList.stream().forEach(claimDetailsEntity -> 
//		{ClaimDetailsDTO claimDetailsDTO = modelMapper.map(claimDetailsEntity, ClaimDetailsDTO.class);
//		FeesDTO feesDTO = (null != claimDetailsEntity.getFeesEntity())? modelMapper.map(claimDetailsEntity.getFeesEntity(), FeesDTO.class):null;
//		SurveyorDTO surveyorDTO = (null != claimDetailsEntity.getSurveyorEntity()) ?modelMapper.map(claimDetailsEntity.getSurveyorEntity(), SurveyorDTO.class): null;
//		PolicyDTO policyDTO = (null != claimDetailsEntity.getPolicyEntity()) ? modelMapper.map(claimDetailsEntity.getPolicyEntity(), PolicyDTO.class): null;
//		
//		claimDetailsDTO.setFeesDTO(feesDTO);
//		claimDetailsDTO.setSurveyorDTO(surveyorDTO);
//		claimDetailsDTO.setPolicyDTO(policyDTO);
//		
//		
//		claimDetailsDTOList.add(claimDetailsDTO);
//		});
//		return claimDetailsDTOList;
//	}

//	@Override
//    public List<ClaimDetailsDTO> getAllOpenClaims(Integer statusId) {
//
//		List<ClaimDetailsDTO> claimDetailsDTOList = new ArrayList<>();
//
//	    List<ClaimDetailsEntity> claimDetailsEntityList =
//	            claimDetailsRepository.findAllByClaimStatus_StatusId(statusId);
//
//	    for (ClaimDetailsEntity claimDetailsEntity : claimDetailsEntityList) {
//
//	        claimDetailsDTOList.add(
//	                convertEntityToDTO(claimDetailsEntity));
//	    }
//
//	    return claimDetailsDTOList;
//    }

//	@Override
//	public void updateClaimAndClaimAmt(String claimId, Integer claimAmt) {
//		
//		Optional<ClaimDetailsEntity> optionalclaimDetailsEntity =
//				claimDetailsRepository.findById(claimId);
//		ClaimDetailsEntity fetchedClaimDetailsEntity = null;
//		if(optionalclaimDetailsEntity.isPresent()) {
//			fetchedClaimDetailsEntity = optionalclaimDetailsEntity.get();
//			
//			fetchedClaimDetailsEntity.setAmountApprovedBySurveyor(claimAmt);
//			
//			claimDetailsRepository.save(fetchedClaimDetailsEntity);
//		}
//	}

	@Override
	public void updateClaimAndClaimAmt(String claimId, Integer claimAmt) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		claim.setAmountApprovedBySurveyor(claimAmt);

		claimDetailsRepository.save(claim);
	}

	@Override
	public ClaimDetailsDTO updateClaimStatus(String claimId, Integer statusId) {

		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		ClaimStatusEntity status = claimStatusRepository.findById(statusId)
				.orElseThrow(() -> new RuntimeException("Claim status not found"));

		claim.setClaimStatus(status);

		if (statusId == 6) {
			claim.setWithdrawClaim(true);
		}

		if (statusId == 7) {
			claim.setInsuranceCompanyApproval(true);
		}

		ClaimDetailsEntity updatedClaim = claimDetailsRepository.save(claim);

		return convertEntityToDTO(updatedClaim);
	}

	@Override
	public List<ClaimReportDTO> getClaimReport(String month, Integer year) {

//		List<ClaimDetailsEntity> claimDetailsList = claimDetailsRepository.findAll();
//		
//		List<ClaimReportDTO> claimReportDTOList = new ArrayList<ClaimReportDTO>();
//		
//		int pendingCount = 0;
//		int newCount = 0;
//		int finalizedCount= 0 ;
//		
//		log.info("size: "+claimDetailsList.size());
//		
//		for(ClaimDetailsEntity claimDetailsEntity: claimDetailsList) {
//			
//			if(claimDetailsEntity.getDateOfAccident().getMonth() == getMonthsMap(month)
//					&& year == (claimDetailsEntity.getDateOfAccident().getYear()+1900)) {
//				
//				if(null == claimDetailsEntity.getSurveyorEntity() && claimDetailsEntity.isClaimStatus()) {
//					newCount++;
//				}else if( claimDetailsEntity.isClaimStatus()) {
//					pendingCount++;
//				}else {
//					finalizedCount++;
//				}
//			}

//		ClaimReportDTO pendingCountDTO = new ClaimReportDTO("Pending Claims", pendingCount, month, year);
//		ClaimReportDTO newCountDTO = new ClaimReportDTO("New Claims", newCount, month, year);
//		ClaimReportDTO finalizedCountDTO = new ClaimReportDTO("Finalized Claims", finalizedCount, month, year);
//		
//		claimReportDTOList.add(pendingCountDTO);
//		claimReportDTOList.add(newCountDTO);
//		claimReportDTOList.add(finalizedCountDTO);
//		
//		
//		return claimReportDTOList;

		List<ClaimDetailsEntity> claimDetailsList = claimDetailsRepository.findAll();

		List<ClaimReportDTO> claimReportDTOList = new ArrayList<>();

		int pendingCount = 0;
		int newCount = 0;
		int finalizedCount = 0;

		for (ClaimDetailsEntity claim : claimDetailsList) {

			if (claim.getDateOfAccident() != null && claim.getDateOfAccident().getMonth() == getMonthsMap(month)
					&& year == claim.getDateOfAccident().getYear() + 1900) {

				Integer statusId = claim.getClaimStatus().getStatusId();

				if (statusId == 1) {
					newCount++;
				} else if (statusId == 5 || statusId == 6 || statusId == 7) {
					finalizedCount++;
				} else {
					pendingCount++;
				}
			}
		}

		claimReportDTOList.add(new ClaimReportDTO("Pending Claims", pendingCount, month, year));
		claimReportDTOList.add(new ClaimReportDTO("New Claims", newCount, month, year));
		claimReportDTOList.add(new ClaimReportDTO("Finalized Claims", finalizedCount, month, year));

		return claimReportDTOList;

	}

	@Override
	public List<ClaimDetailsDTO> getAllOpenClaims() {

		List<Integer> openStatusIds = Arrays.asList(1, 2, 3, 4);

		List<ClaimDetailsEntity> claims = claimDetailsRepository.findAllByClaimStatus_StatusIdIn(openStatusIds);

		List<ClaimDetailsDTO> claimDTOList = new ArrayList<>();

		for (ClaimDetailsEntity claim : claims) {
			claimDTOList.add(convertEntityToDTO(claim));
		}

		return claimDTOList;
	}

	@Override
	public ClaimPaymentReportDTO getPaymentReport(String month, Integer year) {

//		List<ClaimDetailsEntity> claimDetailsList = claimDetailsRepository.findAll();
//		
//		
//		int payment= 0;
//		
//		for(ClaimDetailsEntity claimDetailsEntity: claimDetailsList) {
//			
//			if(claimDetailsEntity.getDateOfAccident().getMonth() == getMonthsMap(month)
//					&& year == claimDetailsEntity.getDateOfAccident().getYear()+1900
//					&& !claimDetailsEntity.isClaimStatus()) {
//				payment = payment + claimDetailsEntity.getAmountApprovedBySurveyor();
//				
//			}
//			
//		}
//		
//		ClaimPaymentReportDTO claimPaymentReportDTO = new ClaimPaymentReportDTO(month, year, payment);
//		
//		return claimPaymentReportDTO;

		List<ClaimDetailsEntity> claimDetailsList = claimDetailsRepository.findAll();

		int payment = 0;

		for (ClaimDetailsEntity claim : claimDetailsList) {

			if (claim.getDateOfAccident() != null && claim.getDateOfAccident().getMonth() == getMonthsMap(month)
					&& year == claim.getDateOfAccident().getYear() + 1900 && claim.getClaimStatus() != null
					&& claim.getClaimStatus().getStatusId() == 7 && claim.getAmountApprovedBySurveyor() != null) {

				payment = payment + claim.getAmountApprovedBySurveyor();
			}
		}

		return new ClaimPaymentReportDTO(month, year, payment);
	}

	private ClaimDetailsDTO convertEntityToDTO(ClaimDetailsEntity claimDetailsEntity) {

		ClaimDetailsDTO claimDetailsDTO = modelMapper.map(claimDetailsEntity, ClaimDetailsDTO.class);
		ClaimStatusDTO claimStatusDTO = claimDetailsEntity.getClaimStatus() != null
				? modelMapper.map(claimDetailsEntity.getClaimStatus(), ClaimStatusDTO.class)
				: null;

		claimDetailsDTO.setClaimStatusDTO(claimStatusDTO);

		FeesDTO feesDTO = claimDetailsEntity.getFeesEntity() != null
				? modelMapper.map(claimDetailsEntity.getFeesEntity(), FeesDTO.class)
				: null;

		SurveyorDTO surveyorDTO = claimDetailsEntity.getSurveyorEntity() != null
				? modelMapper.map(claimDetailsEntity.getSurveyorEntity(), SurveyorDTO.class)
				: null;

		PolicyDTO policyDTO = claimDetailsEntity.getPolicyEntity() != null
				? modelMapper.map(claimDetailsEntity.getPolicyEntity(), PolicyDTO.class)
				: null;

		claimDetailsDTO.setFeesDTO(feesDTO);
		claimDetailsDTO.setSurveyorDTO(surveyorDTO);
		claimDetailsDTO.setPolicyDTO(policyDTO);

		return claimDetailsDTO;
	}

	private Integer getMonthsMap(String month) {

		Map<String, Integer> monthNameNumberMap = new HashMap<>();

		monthNameNumberMap.put("jan", 0);
		monthNameNumberMap.put("feb", 1);
		monthNameNumberMap.put("mar", 2);
		monthNameNumberMap.put("apr", 3);
		monthNameNumberMap.put("may", 4);
		monthNameNumberMap.put("jun", 5);
		monthNameNumberMap.put("jul", 6);
		monthNameNumberMap.put("aug", 7);
		monthNameNumberMap.put("sep", 8);
		monthNameNumberMap.put("oct", 9);
		monthNameNumberMap.put("nov", 10);
		monthNameNumberMap.put("dec", 11);

		return monthNameNumberMap.get(month.toLowerCase());

	}

	@Override
	public List<SurveyorDTO> getSurveyorsByEstimatedLoss(Integer estimatedLoss) {
		List<SurveyorEntity> surveyors = surveyorRepository.findAllByEstimateLimitGreaterThan(estimatedLoss);

		List<SurveyorDTO> surveyorDTOList = new ArrayList<>();

		for (SurveyorEntity surveyor : surveyors) {
			surveyorDTOList.add(modelMapper.map(surveyor, SurveyorDTO.class));
		}

		return surveyorDTOList;
	}

	@Override
	public FeesDTO releaseSurveyorFees(String claimId) {
		ClaimDetailsEntity claim = claimDetailsRepository.findById(claimId)
				.orElseThrow(() -> new RuntimeException("Claim not found"));

		FeesEntity fees = feesRepository.findByEstimateStartLimitLessThanEqualAndEstimateEndLimitGreaterThanEqual(
				claim.getEstimatedLoss(), claim.getEstimatedLoss());

		if (fees == null) {
			throw new RuntimeException("Surveyor fee slab not found");
		}

		claim.setFeesEntity(fees);

		claimDetailsRepository.save(claim);

		return modelMapper.map(fees, FeesDTO.class);
	}

}
