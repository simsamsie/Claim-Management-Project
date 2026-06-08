package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

//import com.cts.entities.ClaimDetailsEntity;
import com.cts.entities.ClaimStatusEntity;

public interface ClaimStatusRepo extends JpaRepository<ClaimStatusEntity, Integer>{

}
