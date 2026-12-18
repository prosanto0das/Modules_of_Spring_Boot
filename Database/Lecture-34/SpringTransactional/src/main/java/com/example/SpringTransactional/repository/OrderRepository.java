package com.example.SpringTransactional.repository;

import com.example.SpringTransactional.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<Order, Long> {


}
