package com.devmarket.engine.service.impl;

import com.devmarket.engine.entity.User;
import com.devmarket.engine.repository.UserRepository;
import com.devmarket.engine.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }
}