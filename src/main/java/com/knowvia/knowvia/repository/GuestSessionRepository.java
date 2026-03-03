package com.knowvia.knowvia.repository;

import com.knowvia.knowvia.entity.GuestSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestSessionRepository extends JpaRepository<GuestSession, Long> {
}