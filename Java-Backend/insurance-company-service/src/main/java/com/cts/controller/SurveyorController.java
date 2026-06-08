package com.cts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.service.ISurveyorService;

@RestController
@RequestMapping("/api/surveyors")
public class SurveyorController {

	@Autowired
	private ISurveyorService surveyorService;
	
	
	@GetMapping("/{estimatedLoss}")
	public ResponseEntity<?> getAllClaims(@PathVariable("estimatedLoss") Integer estimatedLoss){
		return ResponseEntity.ok(surveyorService.findAllByEstimateLimitGreaterThan(estimatedLoss));
	}

}
