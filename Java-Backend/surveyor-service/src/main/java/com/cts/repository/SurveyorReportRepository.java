package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.entities.SurveyorReportEntity;


@Repository
public interface SurveyorReportRepository extends JpaRepository<SurveyorReportEntity, String>{

}
