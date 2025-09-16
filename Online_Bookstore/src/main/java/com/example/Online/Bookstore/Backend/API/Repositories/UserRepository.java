package com.example.Online.Bookstore.Backend.API.Repositories;

import com.example.Online.Bookstore.Backend.API.Entitty.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
