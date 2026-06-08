package com.cts.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.entities.ClaimDetailsEntity;

@Repository
public interface ClaimDetailsRepository extends JpaRepository<ClaimDetailsEntity, String> {

//	List<ClaimDetailsEntity> findAllByClaimStatus(boolean claimStatus);
	
	List<ClaimDetailsEntity> findByPolicyEntityPolicyNo(String policyNo);

	List<ClaimDetailsEntity> findAllByClaimStatus_StatusId(Integer statusId);
	
	List<ClaimDetailsEntity> findAllByClaimStatus_StatusIdIn(List<Integer> statusIds);
}
