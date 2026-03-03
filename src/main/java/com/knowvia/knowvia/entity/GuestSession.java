package com.knowvia.knowvia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "guest_sessions")
public class GuestSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String speakerName;

    // GUEST / VIP / INTERNSHIP
    private String type;

    private LocalDateTime sessionDate;

    private String meetingLink;

    private String createdBy; // teacher email

    // Students who registered
    @ManyToMany
    @JoinTable(
            name = "guest_registrations",
            joinColumns = @JoinColumn(name = "guest_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<User> registeredStudents;

    public GuestSession() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSpeakerName() { return speakerName; }
    public String getType() { return type; }
    public LocalDateTime getSessionDate() { return sessionDate; }
    public String getMeetingLink() { return meetingLink; }
    public String getCreatedBy() { return createdBy; }
    public List<User> getRegisteredStudents() { return registeredStudents; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setSpeakerName(String speakerName) { this.speakerName = speakerName; }
    public void setType(String type) { this.type = type; }
    public void setSessionDate(LocalDateTime sessionDate) { this.sessionDate = sessionDate; }
    public void setMeetingLink(String meetingLink) { this.meetingLink = meetingLink; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public void setRegisteredStudents(List<User> registeredStudents) { this.registeredStudents = registeredStudents; }
}