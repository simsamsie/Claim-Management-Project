package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.entities.PolicyEntity;

@Repository
public interface PolicyRepository extends JpaRepository<PolicyEntity, String>{

}
