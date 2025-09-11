package com.cybage.demo.CBT.repositories;

import com.cybage.demo.CBT.entities.SpringBatchUserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringBatchUserRepository extends JpaRepository<SpringBatchUserModel, String> {
}
