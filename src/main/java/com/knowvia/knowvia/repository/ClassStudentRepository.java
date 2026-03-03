package com.knowvia.knowvia.repository;
    import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.ClassStudent;

public interface ClassStudentRepository extends JpaRepository<ClassStudent, Long> {
    boolean existsByClassIdAndStudentId(Long classId, Long studentId);

    List<ClassStudent> findByStudentId(Long studentId);
}


