package com.cybage.CBT.userProfile.repositories;

import com.cybage.CBT.userProfile.entities.UserProfileModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserProfileModel, Long> {
}
