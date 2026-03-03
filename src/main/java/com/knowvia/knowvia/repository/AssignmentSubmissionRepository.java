package com.knowvia.knowvia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.AssignmentSubmission;

public interface AssignmentSubmissionRepository
        extends JpaRepository<AssignmentSubmission, Long> {
}