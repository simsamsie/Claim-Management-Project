package com.cts.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.SurveyorReportDTO;
import com.cts.service.ISurveyorReportService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class SurveyorReportController {

	@Autowired
	ISurveyorReportService surveyorReportService;

	@PostMapping("/surveyors/new")
	public ResponseEntity<?> createSurvey(@RequestBody SurveyorReportDTO surveyorReportDTO) {

		Map<String,Object> responseMap = new HashMap<>();
		String message = "success";
		
		int status = 500;
		try {
			surveyorReportService.addSurveyReport(surveyorReportDTO);
			status = 200;
			responseMap.put("status", status);
			responseMap.put("message", surveyorReportDTO.getClaimId());
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			responseMap.put("status", status);
			responseMap.put("message", e.getMessage());
			return ResponseEntity.ok(responseMap);
		}

	}
	
	@GetMapping("/surveyors/{claimID}")
	public ResponseEntity<?> getSurveyReport(@PathVariable("claimID") String claimID){
		try {
			SurveyorReportDTO surveyorReportDTO = surveyorReportService.getSurveyReport(claimID);
			return ResponseEntity.ok(surveyorReportDTO);
		} catch (Exception e) {
            return ResponseEntity.of(Optional.empty());
        }
		
	}
	
	@PutMapping("/surveyors")
	public ResponseEntity<?> updateClaim(@RequestBody SurveyorReportDTO surveyorReportDTO){
		Map<String,Object> responseMap = new HashMap<>();
		String message = "success";
		
		int status = 500;
		try {
			surveyorReportService.updateSurveyReport( surveyorReportDTO);
			status = 200;
			responseMap.put("status", status);
			responseMap.put("message", surveyorReportDTO.getClaimId());
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			responseMap.put("status", status);
			responseMap.put("message", e.getMessage());
			return ResponseEntity.ok(responseMap);
        }	
		
	}

}
