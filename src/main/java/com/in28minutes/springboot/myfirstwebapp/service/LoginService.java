package com.in28minutes.springboot.myfirstwebapp.service;

import com.in28minutes.springboot.myfirstwebapp.domain.Login;
import com.in28minutes.springboot.myfirstwebapp.model.LoginInfo;
import com.in28minutes.springboot.myfirstwebapp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoginService {
    @Autowired
    private UserRepository userRepository;

    public Login signup(LoginInfo loginInfo) {
        String username = loginInfo.getUsername().trim();
        String password = loginInfo.getPassword().trim();
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("User already exists");
        }
        Login user = new Login(username, password);
        user = userRepository.saveAndFlush(user);
        return user;
    }

    public Login login(LoginInfo loginInfo) {
        String username = loginInfo.getUsername().trim();
        String password = loginInfo.getPassword().trim();
        Login user = userRepository.findByUsername(username)
                .orElseThrow(() -> {return new RuntimeException("User not found");});
        if (!password.equals(user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return user;
    }
}