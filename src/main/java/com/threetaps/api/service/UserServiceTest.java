package com.threetaps.api.service;



import com.threetaps.api.mapper.UserMapper;
import com.threetaps.api.repository.AcademyRepository;
import com.threetaps.api.repository.UserRepository;
import static org.mockito.ArgumentMatchers.anyString;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.threetaps.api.dto.UserRequest;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    UserRepository userRepository;
    @Mock
    UserMapper userMapper;
    @Mock
    AcademyRepository academyRepository;
    @Mock
    PasswordEncoder passwordEncoder;
    @InjectMocks
    UserService userService;

    @Test
    public void registerWithDuplicatedEmailThrowsException(){
        when(userRepository.existsByEmail(anyString())).thenReturn(true);
    }

}
