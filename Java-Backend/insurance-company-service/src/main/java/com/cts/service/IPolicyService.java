package com.cts.service;

import java.util.List;

import com.cts.dto.PolicyDTO;


public interface IPolicyService {

	PolicyDTO createPolicy(PolicyDTO policyDTO);

	List<PolicyDTO> getAllPolicies();

	PolicyDTO getPolicyById(String policyNo);

	PolicyDTO updatePolicy(String policyNo, PolicyDTO policyDTO);

	PolicyDTO updatePolicyStatus(String policyNo, Integer statusId);

}
