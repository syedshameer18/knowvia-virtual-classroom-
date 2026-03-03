package com.knowvia.knowvia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
    name = "class_students",
    uniqueConstraints = @UniqueConstraint(columnNames = {"classId", "studentId"})
)
@Getter
@Setter
public class ClassStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long classId;
    private Long studentId;
}
