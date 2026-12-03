package com.metro.ServiceImpl;

import org.springframework.stereotype.Service;

import com.metro.entity.User;
import com.metro.repository.UserRepository;
import com.metro.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}