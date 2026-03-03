package com.knowvia.knowvia.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // 🔥 Top Scholars
    List<User> findTop5ByRoleOrderByXpDesc(String role);
}