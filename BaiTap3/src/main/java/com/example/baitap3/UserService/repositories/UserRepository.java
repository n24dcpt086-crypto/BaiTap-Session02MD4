package com.example.baitap3.UserService.repositories;

import com.example.baitap3.UserService.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long> {
}
