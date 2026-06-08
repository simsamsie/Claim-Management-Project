package com.cts.controller;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.ClaimDTO;
import com.cts.proxy.InsuranceCompanyProxy;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class InsurerController {
	
	@Autowired
	private InsuranceCompanyProxy insuranceCompanyProxy;

	
	@PutMapping("/claims")
	public ResponseEntity<?> claimStatusPull(@RequestBody ClaimDTO claimDetailsDTO){
		try {
			insuranceCompanyProxy.claimUpdate(claimDetailsDTO);
			return ResponseEntity.ok(null);
		} catch (Exception e) {
			e.printStackTrace();
            return ResponseEntity.of(Optional.empty());
        }
		
	}
	
	@PostMapping("/claims/addclaim")
	public ResponseEntity<?> addClaim(@RequestBody ClaimDTO claimDetailsDTO){
		try {
			String message = "success";
			
			Date currDate= new Date();
			
			int status = 500;
			
			if(claimDetailsDTO.getEstimatedLoss() <0) {
				message = "Estimated loss cannot be negative";	
			}else if(claimDetailsDTO.getDateOfAccident().after(currDate) ) {
				message = "Date of accident cannot be greater than current date";
			}else {
				Map<String,Object> resp = insuranceCompanyProxy.addClaim(claimDetailsDTO);
				
				status = (Integer) resp.get("status");
				message = (String) resp.get("message");
			}
			
			Map<String,Object> responseMap = new HashMap<>();
			
			responseMap.put("status", status);
			responseMap.put("message", message);
			
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			e.printStackTrace();
            return ResponseEntity.of(Optional.empty());
        }
		
	}
}
