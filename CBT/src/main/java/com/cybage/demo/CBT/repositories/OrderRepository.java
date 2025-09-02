package com.cybage.demo.CBT.repositories;

import com.cybage.demo.CBT.entities.OrdersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrdersModel, Long> {
}
