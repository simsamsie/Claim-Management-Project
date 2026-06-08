package com.cts.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.dto.ClaimStatusDTO;
import com.cts.dto.PaymentStatusDTO;

@Service
public interface IPaymentOfClaimsService {
	
	void paymentStatusPull(String month, Integer year);
	
	PaymentStatusDTO paymentStatusReport(String month, Integer year);

}
