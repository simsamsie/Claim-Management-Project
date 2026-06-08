package com.cts.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.dto.ClaimStatusDTO;

@Service
public interface IPendingStatusReportsService {

	void claimStatusPull(String month, Integer year);
	
	List<ClaimStatusDTO> claimStatusReport(String month, Integer year);
}
