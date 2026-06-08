package com.cts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.service.IFeesService;

@RestController
@RequestMapping("/api/surveyorfees")
public class FeesController {
	
	@Autowired
	private IFeesService feesService;
	
	
	@GetMapping("/{claimId}")
	public ResponseEntity<?> updateSurveyorFees(@PathVariable("claimId") String claimId){
		return ResponseEntity.ok(feesService.updateSurveyorFees(claimId));
	}

}
