package com.cts.proxy;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cts.dto.ClaimStatusDTO;
import com.cts.dto.PaymentStatusDTO;

@FeignClient(name="insurancecompany", url = "http://localhost:8080/api")
public interface InsuranceCompanyProxy {

	@RequestMapping("/claimStatus/report/{month}/{year}")
	public List<ClaimStatusDTO> claimStatusReport(@PathVariable("month") String month,@PathVariable("year") Integer year);

	@RequestMapping("/paymentStatus/report/{month}/{year}")
	public PaymentStatusDTO paymentStatusReport(@PathVariable("month") String month,@PathVariable("year") Integer year);

}
