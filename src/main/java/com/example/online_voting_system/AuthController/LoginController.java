package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.LoginRequestDTO;
import com.example.online_voting_system.Entity.User;
import com.example.online_voting_system.Repository.UserRepository;
import com.example.online_voting_system.util.JWtUtil;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class LoginController {
    UserRepository userRepository;
    JWtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    public LoginController(UserRepository userRepository, JWtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (passwordEncoder.matches(request.getPassword(),user.getPassword())) {
            String token=jwtUtil.generateToken(user.getEmail(),user.getRole());
            return "login Successfully  "+token;
        }

        return "Invalid credentials";
    }


}
