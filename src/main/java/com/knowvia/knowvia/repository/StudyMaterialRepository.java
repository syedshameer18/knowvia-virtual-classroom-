package com.knowvia.knowvia.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.StudyMaterial;

public interface StudyMaterialRepository extends JpaRepository<StudyMaterial, Long> {

    List<StudyMaterial> findBySubjectIgnoreCase(String subject);
}