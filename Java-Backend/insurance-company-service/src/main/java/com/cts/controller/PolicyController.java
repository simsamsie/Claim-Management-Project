package com.cts.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.PolicyDTO;
import com.cts.handler.ResponseHandler;
import com.cts.service.IPolicyService;

//@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class PolicyController {

	private static final Logger log =
            LoggerFactory.getLogger(PolicyController.class);

    @Autowired
    private IPolicyService policyService;

    @PostMapping("/policies/new")
    public ResponseEntity<?> createPolicy(@RequestBody PolicyDTO policyDTO) {

        try {
            PolicyDTO responseDTO = policyService.createPolicy(policyDTO);

            return ResponseHandler.generateResponse(
                    "Policy created successfully",
                    HttpStatus.OK,
                    responseDTO);

        } catch (Exception e) {
            log.error("Error while creating policy", e);

            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null);
        }
    }
    
    @GetMapping("/getAllPolicies")
    public ResponseEntity<?> getAllPolicies() {

        try {

            return ResponseHandler.generateResponse(
                    "Policies fetched successfully",
                    HttpStatus.OK,
                    policyService.getAllPolicies());

        } catch (Exception e) {

            log.error("Error fetching policies", e);

            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null);
        }
    }
    
    @GetMapping("/policies/policyNo/{policyNo}")
    public ResponseEntity<?> getPolicy(@PathVariable(name = "policyNo") String policyNo) {

        try {

            return ResponseHandler.generateResponse(
                    "Policy fetched successfully",
                    HttpStatus.OK,
                    policyService.getPolicyById(policyNo));

        } catch (Exception e) {

            log.error("Error fetching policy", e);

            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null);
        }
    }
    
    @PutMapping("/updatePolicies/policyNo/{policyNo}")
    public ResponseEntity<?> updatePolicy(
            @PathVariable(name = "policyNo") String policyNo,
            @RequestBody PolicyDTO policyDTO) {

        try {

            return ResponseHandler.generateResponse(
                    "Policy updated successfully",
                    HttpStatus.OK,
                    policyService.updatePolicy(policyNo, policyDTO));

        } catch (Exception e) {

            log.error("Error updating policy", e);

            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null);
        }
    }
    
    @PutMapping("/policies/{policyNo}/status/{status}")
    public ResponseEntity<?> updatePolicyStatus(
            @PathVariable String policyNo,
            @PathVariable Integer statusId) {

        try {

            return ResponseHandler.generateResponse(
                    "Policy status updated successfully",
                    HttpStatus.OK,
                    policyService.updatePolicyStatus(policyNo, statusId));

        } catch (Exception e) {

            log.error("Error updating policy status", e);

            return ResponseHandler.generateResponse(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null);
        }
    }

}
