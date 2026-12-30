package com.threetaps.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.threetaps.api.dto.UserRequest;
import com.threetaps.api.dto.UserResponse;
import com.threetaps.api.entity.Academy;
import com.threetaps.api.entity.User;
import com.threetaps.api.entity.enums.Role;
import com.threetaps.api.entity.enums.UserStatus;
import com.threetaps.api.exceptions.EmailAlreadyRegisteredException;
import com.threetaps.api.exceptions.ResourceNotFoundException;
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

    public UserResponse register(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.email())) {
            throw new EmailAlreadyRegisteredException("E-mail já cadastrado");
        }
        Academy academy = academyRepository.findById(userRequest.academyId())
        .orElseThrow(()-> new ResourceNotFoundException("Academia não Encontrada"));
        User user = userMapper.toEntity(userRequest);
        user.setAcademy(academy);
        user.setRole(Role.STUDENT); 
        user.setStatus(UserStatus.PENDING);
        user.setPasswordHash(passwordEncoder.encode(userRequest.password()));
        return userMapper.toResponse(userRepository.save(user));
    }

}
