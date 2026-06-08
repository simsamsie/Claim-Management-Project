package com.cts.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.entities.SurveyorEntity;

@Service
public interface ISurveyorService {

	List<SurveyorEntity> findAllByEstimateLimitGreaterThan(Integer estimatedLoss);
}
