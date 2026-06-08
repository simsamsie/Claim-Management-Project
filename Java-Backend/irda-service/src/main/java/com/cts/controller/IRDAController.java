package com.cts.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.ClaimStatusDTO;
import com.cts.dto.PaymentStatusDTO;
import com.cts.service.IPaymentOfClaimsService;
import com.cts.service.IPendingStatusReportsService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/irda")
public class IRDAController {
	
	@Autowired
	private IPaymentOfClaimsService paymentOfClaimsService;
	
	@Autowired
	private IPendingStatusReportsService pendingStatusReportsService;
	
	@GetMapping("/test")
	public ResponseEntity<?> test(){
		try {
			System.out.println("testing");
			return ResponseEntity.ok("Success");
		} catch (Exception e) {
            return ResponseEntity.of(Optional.empty());
        }
		
	}

	
	@GetMapping("/claimStatus/pull/{month}/{year}")
	public ResponseEntity<?> claimStatusPull(@PathVariable("month") String month,@PathVariable("year") Integer year){
		try {
			pendingStatusReportsService.claimStatusPull(month, year);
			return ResponseEntity.ok(null);
		} catch (Exception e) {
			e.printStackTrace();
            return ResponseEntity.of(Optional.empty());
        }
		
	}
	
	@GetMapping("/paymentStatus/pull/{month}/{year}")
	public ResponseEntity<?> paymentStatusPull(@PathVariable("month") String month,@PathVariable("year") Integer year){
		try {
			paymentOfClaimsService.paymentStatusPull(month, year);
			return ResponseEntity.ok(null);
		} catch (Exception e) {
            return ResponseEntity.of(Optional.empty());
        }
		
	}
	
	
	@GetMapping("/claimStatus/report/{month}/{year}")
	public ResponseEntity<?> claimStatusReport(@PathVariable("month") String month,@PathVariable("year") Integer year){
		try {
			List<ClaimStatusDTO> claimStatusDTOList = pendingStatusReportsService.claimStatusReport(month, year);
			return ResponseEntity.ok(claimStatusDTOList);
		} catch (Exception e) {
            return ResponseEntity.of(Optional.empty());
        }
		
	}
	
	@GetMapping("/paymentStatus/report/{month}/{year}")
	public ResponseEntity<?> paymentStatusReport(@PathVariable("month") String month,@PathVariable("year") Integer year){
		try {
			PaymentStatusDTO paymentStatusDTO = paymentOfClaimsService.paymentStatusReport(month, year);
			return ResponseEntity.ok(paymentStatusDTO);
		} catch (Exception e) {
            return ResponseEntity.of(Optional.empty());
        }
		
	}
}
