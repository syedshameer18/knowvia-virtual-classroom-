package com.knowvia.knowvia.controller;

import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // ✅ TOP SCHOLARS (SORTED BY XP DESC)
    @GetMapping("/top-scholars")
    public List<User> getTopScholars() {

        List<User> students = userRepository.findAll()
                .stream()
                .filter(u -> "STUDENT".equals(u.getRole()))
                .sorted(Comparator.comparingInt(User::getXp).reversed())
                .toList();

        return students;
    }
}