package com.ecoride.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecoride.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}