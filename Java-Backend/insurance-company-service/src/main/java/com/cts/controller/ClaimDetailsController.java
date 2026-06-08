package com.cts.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.ClaimDetailsDTO;
import com.cts.dto.ClaimPaymentReportDTO;
import com.cts.dto.ClaimReportDTO;
import com.cts.dto.FeesDTO;
import com.cts.dto.SurveyorDTO;
import com.cts.entities.ClaimDetailsEntity;
import com.cts.exceptions.MaximumClaimLimitReachedException;
import com.cts.handler.ResponseHandler;
import com.cts.service.IClaimService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class ClaimDetailsController {
	
	@Autowired
	private IClaimService claimService;
	
	
//	@GetMapping("/claims")
//	public ResponseEntity<?> getAllClaims(){
//		try {
//			List<ClaimDetailsDTO> claimDetailsDTOList = claimService.findAllByClaimStatus(true);
//			return ResponseEntity.ok(claimDetailsDTOList);
//		} catch (Exception e) {
//			log.error("Error list claims", e);
//            return ResponseEntity.of(Optional.empty());
//        }
//		
//	}
	// Endpoint 1: GET /api/claims
	@GetMapping("/claims")
	public ResponseEntity<?> getAllOpenClaims() {

	        List<ClaimDetailsDTO> claims =
	                claimService.getAllOpenClaims();

	        return ResponseEntity.ok(claims);

	    
	}
//	@GetMapping("/claims")
//    public ResponseEntity<?> getAllOpenClaims(Integer statusId) {
//		
//        try {
//            List<ClaimDetailsDTO> claims =
//                    claimService.getAllOpenClaims(statusId);
//
//            return ResponseEntity.ok(claims);
//
//        } catch (Exception e) {
//            log.error("Error while fetching open claims", e);
//            return ResponseEntity.ok(errorResponse(e.getMessage()));
//        }
//        
//       
//    }
	
	

	// Endpoint 2: POST /api/claims/new
    @PostMapping("/claims/new")
    public ResponseEntity<?> createNewClaim(@RequestBody ClaimDetailsDTO claimDetailsDTO) throws MaximumClaimLimitReachedException {
            ClaimDetailsDTO claimResponse = claimService.createClaim(claimDetailsDTO);

            Map<String, Object> response = new HashMap<>();
            response.put("status", 200);
            response.put("message", "Claim created successfully");
            response.put("claimId", claimResponse.getClaimId());

            return ResponseEntity.ok(response);

    }


//	@PostMapping("/claims/new")
//	public ResponseEntity<?> createNewClaim(@RequestBody ClaimDetailsDTO claimDetailsDTO){
//		
//		Map<String,Object> responseMap = new HashMap<>();
//		String message = "success";
//		
//		int status = 500;
//		
//		try {
//			ClaimDetailsDTO claimResponseDTO = claimService.createClaim(claimDetailsDTO);
//			status = 200;
//			responseMap.put("status", status);
//			responseMap.put("message", claimResponseDTO.getClaimId());
//			return ResponseEntity.ok(responseMap);
//		} catch (Exception e) {
//			log.error("Error In Creating new claim", e);
//			responseMap.put("status", status);
//			responseMap.put("message", e.getMessage());
//			return ResponseEntity.ok(responseMap);
//        }	
//		
//		}
    
 // Endpoint 3: GET /api/surveyors/{estimatedLoss}
    @GetMapping("/surveyors/{estimatedLoss}")
    public ResponseEntity<?> getSurveyorsByEstimatedLoss(
            @PathVariable Integer estimatedLoss) {
            List<SurveyorDTO> surveyors =
                    claimService.getSurveyorsByEstimatedLoss(estimatedLoss);

            return ResponseHandler.generateResponse(
                    "Surveyors fetched successfully",
                    HttpStatus.OK,
                    surveyors);
       
    }
	
 
//    @GetMapping("/surveyors/{estimatedLoss}")
//    public ResponseEntity<?> getSurveyorsByEstimatedLoss(
//            @PathVariable Integer estimatedLoss) {
//        try {
//            List<SurveyorDTO> surveyors =
//                    claimService.getSurveyorsByEstimatedLoss(estimatedLoss);
//
//            return ResponseEntity.ok(surveyors);
//
//        } catch (Exception e) {
//            log.error("Error while fetching surveyors", e);
//            return ResponseEntity.ok(errorResponse(e.getMessage()));
//        }
//    }
    
//	@PutMapping("/claims/update")
//	public ResponseEntity<?> updateClaim(@RequestBody ClaimDetailsDTO claimDetailsDTO){
//		
//		Map<String,Object> responseMap = new HashMap<>();
//		String message = "success";
//		
//		int status = 500;
//		try {
//			claimService.updateClaim(claimDetailsDTO.getClaimId(), claimDetailsDTO);
//			status = 200;
//			responseMap.put("status", status);
//			responseMap.put("message", claimDetailsDTO.getClaimId());
//			return ResponseEntity.ok(responseMap);
//		} catch (Exception e) {
//			log.error("Error In Updating claim", e);
//			responseMap.put("status", status);
//			responseMap.put("message", e.getMessage());
//			return ResponseEntity.ok(responseMap);
//        }	
//		
//	}
	
	// Endpoint 4: PUT /api/updateClaims/claimId/{claimId}
    @PutMapping("/updateClaims/claimId/{claimId}")
    public ResponseEntity<?> updateClaim(@PathVariable(name = "claimId") String claimId,
                                         @RequestBody ClaimDetailsDTO claimDetailsDTO) {
       
            claimService.updateClaim(claimId, claimDetailsDTO);

            Map<String, Object> response = new HashMap<>();
            response.put("status", 200);
            response.put("message", "Claim updated successfully");

            return ResponseEntity.ok(response);

        
    }
	
    @PutMapping("/claims/{claimId}/status/{statusId}")
    public ResponseEntity<?> updateClaimStatus(
            @PathVariable String claimId,
            @PathVariable Integer statusId) {

        
            ClaimDetailsDTO response =
                    claimService.updateClaimStatus(claimId, statusId);

            return ResponseHandler.generateResponse(
                    "Claim status updated successfully",
                    HttpStatus.OK,
                    response);

       
    }
    
//	@PutMapping("/claims/{claimId}/{claimant}/update")
//	public ResponseEntity<?> updateClaim(@PathVariable("claimId") String claimId,@PathVariable("claimant") Integer claimant){
//		try {
//			claimService.updateClaimAndClaimAmt(claimId, claimant);
//			return ResponseEntity.ok(null);
//		} catch (Exception e) {
//			log.error("Error In Updating claim", e);
//			return ResponseEntity.of(Optional.empty());
//        }	
//		
//	}
	
	
    
 // Endpoint 5: PUT /api/surveyorfees/{claimId}
//    @PutMapping("/surveyorfees/{claimId}")
//    public ResponseEntity<?> releaseSurveyorFees(@PathVariable String claimId) {
//        try {
//            FeesDTO feesDTO = claimService.releaseSurveyorFees(claimId);
//
//            return ResponseEntity.ok(feesDTO);
//
//        } catch (Exception e) {
//            log.error("Error while releasing surveyor fees", e);
//            return ResponseEntity.ok(errorResponse(e.getMessage()));
//        }
//    }
    @PutMapping("/surveyorfees/claimId/{claimId}")
    public ResponseEntity<?> releaseSurveyorFees(
            @PathVariable(name = "claimId") String claimId) {

       

            FeesDTO feesDTO =
                    claimService.releaseSurveyorFees(claimId);

            return ResponseHandler.generateResponse(
                    "Surveyor fee released successfully",
                    HttpStatus.OK,
                    feesDTO);

        
    }
    
 // Endpoint 6: PUT /api/claims/{claimId}/{claimant}/update
    @PutMapping("/claims/claimId/{claimId}/claimAmt/{claimant}")
    public ResponseEntity<?> updateClaimAmount(@PathVariable(name = "claimId") String claimId,
                                               @PathVariable(name = "claimAmt") Integer claimAmt) {
    
            claimService.updateClaimAndClaimAmt(claimId, claimAmt);

            Map<String, Object> response = new HashMap<>();
            response.put("status", 200);
            response.put("message", "Claim amount updated successfully");

            return ResponseEntity.ok(response);

        
    }
    
    
//	@GetMapping("/claimStatus/report/{month}/{year}")
//	public ResponseEntity<?> getClaimReport(@PathVariable("month") String month,@PathVariable("year") Integer year){
//		try {
//			List<ClaimReportDTO> claimReportDTOList = claimService.getClaimReport(month, year);
//			return ResponseEntity.ok(claimReportDTOList);
//		} catch (Exception e) {
//			log.error("Error in claimStatus report", e);
//            return ResponseEntity.of(Optional.empty());
//        }
//		
//	}
    
 // Endpoint 7: GET /api/claimStatus/report//month{month}/year/{year}
    @GetMapping("/claimStatus/report/month/{month}/year/{year}")
    public ResponseEntity<?> getClaimReport(@PathVariable(name= "month") String month,
                                            @PathVariable(name = "year") Integer year) {
        
            List<ClaimReportDTO> report =
                    claimService.getClaimReport(month, year);

            return ResponseEntity.ok(report);

        
    }
	
//	@GetMapping("/paymentStatus/report/{month}/{year}")
//	public ResponseEntity<?> getPaymentReport(@PathVariable("month") String month,@PathVariable("year") Integer year){
//		try {
//			ClaimPaymentReportDTO claimPaymentReportDTO = claimService.getPaymentReport(month, year);
//			return ResponseEntity.ok(claimPaymentReportDTO);
//		} catch (Exception e) {
//			log.error("Error in paymentStatus report", e);
//            return ResponseEntity.of(Optional.empty());
//        }
//		
//	}
    
 // Endpoint 8: GET /api/paymentStatus/report/month/{month}/year/{year}
    @GetMapping("/paymentStatus/report/month/{month}/year/{year}")
    public ResponseEntity<?> getPaymentReport(@PathVariable(name = "month") String month,
                                              @PathVariable(name = "year") Integer year) {
       
            ClaimPaymentReportDTO report =
                    claimService.getPaymentReport(month, year);

            return ResponseEntity.ok(report);

        
    }
    
    

}
