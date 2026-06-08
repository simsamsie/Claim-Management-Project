package com.cts.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name="insurancecompany", url = "http://localhost:8080/api")
public interface InsuranceCompanyProxy {

	@PutMapping("/claims/{claimId}/{claimant}/update")
	public void claimUpdateTotalAmount(@PathVariable("claimId") String claimId,@PathVariable("claimant") Integer claimant);


}
