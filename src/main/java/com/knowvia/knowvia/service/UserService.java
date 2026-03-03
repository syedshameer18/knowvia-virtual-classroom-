package com.knowvia.knowvia.service;

import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return null;
        }

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            return null;
        }

        return user;
    }
public User register(String email, String rawPassword, String role,String name) {

    // check duplicate email
    if (userRepository.findByEmail(email).isPresent()) {
        return null;
    }

    User user = new User();
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(rawPassword)); // 🔐 bcrypt
    user.setRole(role == null || role.isBlank() ? "USER" : role);
user.setName(name);
    return userRepository.save(user);
}

}
