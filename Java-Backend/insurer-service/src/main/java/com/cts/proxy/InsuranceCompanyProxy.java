package com.cts.proxy;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cts.dto.ClaimDTO;

@FeignClient(name="insurancecompany", url = "http://localhost:8080/api")
public interface InsuranceCompanyProxy {

	@PutMapping("/claims/update")
	public void claimUpdate(@RequestBody ClaimDTO claimDetailsDTO);

	@PostMapping("/claims/new")
	public Map<String,Object> addClaim(@RequestBody ClaimDTO claimDetailsDTO);

}
