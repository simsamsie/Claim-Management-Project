package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.entities.SurveyorEntity;

@Repository
public interface SurveyorRepository extends JpaRepository<SurveyorEntity, Integer> {

	List<SurveyorEntity> findAllByEstimateLimitGreaterThan(Integer estimatedLoss);

//	SurveyorEntity findFirstByEstimateLimitGreaterThanEqualOrderByEstimateLimitAsc(Integer estimatedLoss);
	SurveyorEntity findFirstByEstimateLimitGreaterThanEqualOrderByEstimateLimitAsc(Integer estimatedLoss);
}
