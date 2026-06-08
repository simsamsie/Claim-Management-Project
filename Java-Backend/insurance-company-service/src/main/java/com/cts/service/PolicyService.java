package com.cts.service;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import com.cts.dto.PolicyDTO;
import com.cts.entities.PolicyEntity;
import com.cts.entities.PolicyStatusEntity;
import com.cts.repository.PolicyRepository;
import com.cts.repository.PolicyStatusRepository;

public class PolicyService implements IPolicyService {

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private PolicyRepository policyRepository;
	
	@Autowired
	private PolicyStatusRepository policyStatusRepository;
	
	@Override
	public PolicyDTO createPolicy(PolicyDTO policyDTO) {
		String lastName = policyDTO.getInsuredLastName();
        String vehicleNo = policyDTO.getVehicleNo();

        if (lastName == null || lastName.length() < 2) {
            throw new RuntimeException("Last name must have at least 2 characters");
        }

        if (vehicleNo == null || vehicleNo.length() < 3) {
            throw new RuntimeException("Vehicle number must have at least 3 characters");
        }

        String firstTwoLetters = lastName.substring(0, 2).toUpperCase();

        String digitsOnly = vehicleNo.replaceAll("[^0-9]", "");

        if (digitsOnly.length() < 3) {
            throw new RuntimeException("Vehicle number must contain at least 3 digits");
        }

        String lastThreeVehicleDigits =
                digitsOnly.substring(digitsOnly.length() - 3);

        String year = String.valueOf(Year.now().getValue()).substring(2);

        String policyNo = firstTwoLetters + lastThreeVehicleDigits + year;

        PolicyEntity policyEntity = new PolicyEntity();

        policyEntity.setPolicyNo(policyNo);
        policyEntity.setInsuredFirstName(policyDTO.getInsuredFirstName());
        policyEntity.setInsuredLastName(policyDTO.getInsuredLastName());
        policyEntity.setDateOfInsurance(policyDTO.getDateOfInsurance());
        policyEntity.setEmailId(policyDTO.getEmailId());
        policyEntity.setVehicleNo(policyDTO.getVehicleNo());
        policyEntity.setStatusId(policyDTO.getPolicyStatusDTO().getStatusId());

        PolicyEntity savedPolicy = policyRepository.save(policyEntity);

        return modelMapper.map(savedPolicy, PolicyDTO.class);
	}

	
	@Override
	public List<PolicyDTO> getAllPolicies() {

	    List<PolicyEntity> policies = policyRepository.findAll();

	    return policies.stream()
	            .map(policy -> modelMapper.map(policy, PolicyDTO.class))
	            .collect(Collectors.toList());
	}
	
	@Override
	public PolicyDTO getPolicyById(String policyNo) {

	    PolicyEntity policy = policyRepository.findById(policyNo)
	            .orElseThrow(() -> new RuntimeException("Policy not found"));

	    return modelMapper.map(policy, PolicyDTO.class);
	}
	
	@Override
	public PolicyDTO updatePolicy(String policyNo, PolicyDTO policyDTO) {

	    PolicyEntity policy = policyRepository.findById(policyNo)
	            .orElseThrow(() -> new RuntimeException("Policy not found"));

	    policy.setInsuredFirstName(policyDTO.getInsuredFirstName());
	    policy.setInsuredLastName(policyDTO.getInsuredLastName());
	    policy.setEmailId(policyDTO.getEmailId());
	    policy.setVehicleNo(policyDTO.getVehicleNo());

	    PolicyEntity updatedPolicy = policyRepository.save(policy);

	    return modelMapper.map(updatedPolicy, PolicyDTO.class);
	}
	
	@Override
	public PolicyDTO updatePolicyStatus(String policyNo, Integer statusId) {

	    PolicyEntity policy = policyRepository.findById(policyNo)
	            .orElseThrow(() -> new RuntimeException("Policy not found"));

	    PolicyStatusEntity status = policyStatusRepository.findById(statusId)
	            .orElseThrow(() -> new RuntimeException("Policy status not found"));

	    policy.setPolicyStatus(status);

	    PolicyEntity updatedPolicy = policyRepository.save(policy);
	     
	    return modelMapper.map(updatedPolicy, PolicyDTO.class);
	}
}
