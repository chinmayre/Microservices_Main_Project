package com.cybage.CBT.orders.repositories;

import com.cybage.CBT.orders.entities.OrdersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrdersModel, Long> {

//    @Query("SELECT o FROM OrdersModel o JOIN o.products p WHERE p.prodId = :prodId")
//    List<OrdersModel> findOrdersByProductId(@Param("prodId") Long prodId);

    @Query("SELECT o FROM OrdersModel o JOIN o.products p WHERE p = :prodId")
    List<OrdersModel> findByProductId(@Param("prodId") Long prodId);

    @Query("SELECT o FROM OrdersModel o WHERE o.userProfile = :userId")
    List<OrdersModel> findByUserId(@Param("userId") Long userId);

}
