package com.example.TaskManagement.service;

import com.example.TaskManagement.entity.User;
import com.example.TaskManagement.repository.UserRepository;
import com.example.TaskManagement.utils.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

public class AuthService {
    private UserRepository userRepository;
    private JwtUtils jwtUtils;
    public AuthService(UserRepository userRepository, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }

    PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    public String registerUser(String username,String password){
        if(userRepository.findByUsername(username).isPresent()){
            return "Username already exists";
        }
        String encodedPassword=passwordEncoder.encode(password);
        User user=new User();
        user.setUsername(username);
        user.setPassword(encodedPassword);
        userRepository.save(user);
        return jwtUtils.generateToken(username);
    }

    public String loginUser(String username,String password){
        var user=userRepository.findByUsername(username);
        if(user.isPresent() && passwordEncoder.matches(password,user.get().getPassword().toString())){
            return jwtUtils.generateToken(username);
        }
        return "Invalid username or password";
    }

}
