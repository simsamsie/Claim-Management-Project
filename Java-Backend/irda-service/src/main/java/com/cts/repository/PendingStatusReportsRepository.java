package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entities.PendingStatusReportsEntity;

public interface PendingStatusReportsRepository  extends JpaRepository<PendingStatusReportsEntity, String>{

	List<PendingStatusReportsEntity> findAllByMonthAndYear(String month, Integer year);
}
