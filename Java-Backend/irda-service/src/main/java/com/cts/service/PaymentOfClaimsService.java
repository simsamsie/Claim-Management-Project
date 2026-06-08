package com.cts.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.dto.PaymentStatusDTO;
import com.cts.entities.PaymentOfClaimsEntity;
import com.cts.proxy.InsuranceCompanyProxy;
import com.cts.repository.PaymentOfClaimsRepository;

@Component
public class PaymentOfClaimsService implements IPaymentOfClaimsService{

	@Autowired
	private InsuranceCompanyProxy insuranceCompanyProxy;
	
	@Autowired
	private PaymentOfClaimsRepository paymentOfClaimsRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Override
	public void paymentStatusPull(String month, Integer year) {
		
		List<PaymentOfClaimsEntity> paymentClaimsList =
				paymentOfClaimsRepository.findAllByMonthAndYear(month, year);
		
		paymentOfClaimsRepository.deleteAll(paymentClaimsList);
		
		
		paymentOfClaimsRepository.flush();
		
		
		PaymentStatusDTO paymentStatusList = insuranceCompanyProxy.paymentStatusReport(month, year);
		
		PaymentOfClaimsEntity paymentOfClaimsEntity =
				modelMapper.map(paymentStatusList, PaymentOfClaimsEntity.class);
		
		paymentOfClaimsEntity.setReportId("PS"+month.toUpperCase()+year);
		
		
		paymentOfClaimsRepository.save(paymentOfClaimsEntity);
		
		
	}

	@Override
	public PaymentStatusDTO paymentStatusReport(String month, Integer year) {
		List<PaymentOfClaimsEntity> paymentClaimsList =
				paymentOfClaimsRepository.findAllByMonthAndYear(month, year);
		
		PaymentStatusDTO paymentStatus = new PaymentStatusDTO();
		
		if(paymentClaimsList.size() > 0) {
			paymentStatus = modelMapper.map(paymentClaimsList.get(0), PaymentStatusDTO.class);
		}
				
		return paymentStatus;
	}

}
