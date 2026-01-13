
package com.example.ordersservicejava.repo;
import com.example.ordersservicejava.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepo extends JpaRepository<Order, Long> {}
