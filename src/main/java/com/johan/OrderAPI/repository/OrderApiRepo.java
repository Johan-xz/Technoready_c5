package com.johan.OrderAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.johan.OrderAPI.model.OrderApiModel;

@Repository
public interface OrderApiRepo extends JpaRepository<OrderApiModel, Long>{

    
}
