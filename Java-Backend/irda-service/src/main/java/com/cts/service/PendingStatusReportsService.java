package com.cts.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cts.dto.ClaimStatusDTO;
import com.cts.entities.PendingStatusReportsEntity;
import com.cts.proxy.InsuranceCompanyProxy;
import com.cts.repository.PendingStatusReportsRepository;

@Component
public class PendingStatusReportsService implements IPendingStatusReportsService{


	@Autowired
	private InsuranceCompanyProxy insuranceCompanyProxy;
	
	@Autowired
	private PendingStatusReportsRepository pendingStatusReportsRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Override
	public void claimStatusPull(String month, Integer year) {
		
		List<PendingStatusReportsEntity> pendingStatusEntityList = 
				pendingStatusReportsRepository.findAllByMonthAndYear(month, year);
		
		pendingStatusReportsRepository.deleteAll(pendingStatusEntityList);
		
		List<ClaimStatusDTO> claimStatusDtoList = insuranceCompanyProxy.claimStatusReport(month, year);
		
		for (ClaimStatusDTO claimStatusDTO : claimStatusDtoList) {
			PendingStatusReportsEntity pendingStatusReportsEntity = 
					modelMapper.map(claimStatusDTO, PendingStatusReportsEntity.class);
			
			String reportId = "CS"+month.toUpperCase()+year;
			
			if(claimStatusDTO.getStage().toLowerCase().contains("new")) {
				reportId = reportId+"N";
			}else if(claimStatusDTO.getStage().toLowerCase().contains("pending")) {
				reportId = reportId+"P";
			}else if(claimStatusDTO.getStage().toLowerCase().contains("finalized")) {
				reportId = reportId+"F";
			}
			
			pendingStatusReportsEntity.setReportId(reportId);
			
			pendingStatusReportsRepository.save(pendingStatusReportsEntity);
		}
	}

	@Override
	public List<ClaimStatusDTO> claimStatusReport(String month, Integer year) {
		
		List<PendingStatusReportsEntity> pendingStatusEntityList =  
				pendingStatusReportsRepository.findAllByMonthAndYear(month, year);
		
		List<ClaimStatusDTO> claimStatusList = new ArrayList<>();
		
		for (PendingStatusReportsEntity pendingStatusReportsEntity : pendingStatusEntityList) {
			ClaimStatusDTO claimStatusDTO = 
					modelMapper.map(pendingStatusReportsEntity, ClaimStatusDTO.class);
			
			claimStatusList.add(claimStatusDTO);
		}
		
		return claimStatusList;
	}

}
