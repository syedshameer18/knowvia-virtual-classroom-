package com.knowvia.knowvia.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.Classroom;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    Optional<Classroom> findByJoinCode(String joinCode);
    List<Classroom> findByLiveTrue();
}
