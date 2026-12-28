package com.threetaps.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
        this.userRepository = null;
        this.userMapper = null;
        this.academyRepository = null;
        this.passwordEncoder = null;
    }
    

    
}
