package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.entities.PaymentOfClaimsEntity;

@Repository
public interface PaymentOfClaimsRepository extends JpaRepository<PaymentOfClaimsEntity, String>{
	
	List<PaymentOfClaimsEntity> findAllByMonthAndYear(String month, Integer year);

}
