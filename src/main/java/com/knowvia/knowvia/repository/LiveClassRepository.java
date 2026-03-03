package com.knowvia.knowvia.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.knowvia.knowvia.entity.LiveClass;

public interface LiveClassRepository extends JpaRepository<LiveClass, Long> {

    Optional<LiveClass> findByClassIdAndIsLiveTrue(Long classId);
}
