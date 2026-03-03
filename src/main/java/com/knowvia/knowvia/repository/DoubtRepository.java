package com.knowvia.knowvia.repository;

import com.knowvia.knowvia.entity.Doubt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoubtRepository extends JpaRepository<Doubt, Long> {
}