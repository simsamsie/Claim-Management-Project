package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entities.FeesEntity;

public interface FeesRepository extends JpaRepository<FeesEntity, Integer>{
	
	FeesEntity findByEstimateStartLimitLessThanEqualAndEstimateEndLimitGreaterThanEqual(Integer estimateLimitStart, Integer estimateLimitEnd);

}
