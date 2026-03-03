package com.knowvia.knowvia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "classes")
@Getter
@Setter
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;
    private String joinCode;
    private Long teacherId;

    // 🔴 ADD THIS
    private boolean live;   // true = class is live, false = not live
}
