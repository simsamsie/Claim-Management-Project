package com.cts.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entities.PolicyEntity;
import com.cts.entities.PolicyStatusEntity;


public interface PolicyStatusRepository extends JpaRepository<PolicyStatusEntity, Integer> {

	Optional<PolicyEntity> findByStatusId(Integer statusId);

}
