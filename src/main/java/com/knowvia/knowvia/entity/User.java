package com.knowvia.knowvia.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    private String name;
    private String profileImage;

    // ✅ ADD SUBJECT
    private String subject;

    // 🔥 ADD XP
    private int xp = 0;

    public User() {}

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getName() { return name; }
    public String getProfileImage() { return profileImage; }
    public String getSubject() { return subject; }   // ✅ NEW
    public int getXp() { return xp; }

    public void setId(Long id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public void setName(String name) { this.name = name; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
    public void setSubject(String subject) { this.subject = subject; } // ✅ NEW
    public void setXp(int xp) { this.xp = xp; }
}