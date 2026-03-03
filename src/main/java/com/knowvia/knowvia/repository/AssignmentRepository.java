package com.knowvia.knowvia.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findBySubjectIgnoreCase(String subject);
}