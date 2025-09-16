package com.example.Online.Bookstore.Backend.API.Repositories;

import com.example.Online.Bookstore.Backend.API.Entitty.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
