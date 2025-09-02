package com.cybage.demo.CBT.repositories;

import com.cybage.demo.CBT.entities.UserProfileModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserProfileModel, Long> {
}
