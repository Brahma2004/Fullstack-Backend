package com.codewithbrahma.Fullstack_Backend.repository;

import com.codewithbrahma.Fullstack_Backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
