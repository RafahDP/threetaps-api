package com.threetaps.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.threetaps.api.dto.AcademyRequest;
import com.threetaps.api.dto.UserRequest;
import com.threetaps.api.dto.UserResponse;
import com.threetaps.api.mapper.UserMapper;
import com.threetaps.api.repository.AcademyRepository;
import com.threetaps.api.repository.UserRepository;

@Service

public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AcademyRepository academyRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
        UserRepository userRepository,
        UserMapper userMapper,
        AcademyRepository academyRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.academyRepository = academyRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public UserResponse register(UserRequest userRequest){
        if (userRepository.existsByEmail(userRequest.email())) {
            throw new RuntimeException("E-mail já cadastrado");
        }
    }
    

    
}
