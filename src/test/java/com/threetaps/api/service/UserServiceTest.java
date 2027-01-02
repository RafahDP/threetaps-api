package com.threetaps.api.service;



import com.threetaps.api.mapper.UserMapper;
import com.threetaps.api.repository.AcademyRepository;
import com.threetaps.api.repository.UserRepository;
import com.threetaps.api.exceptions.EmailAlreadyRegisteredException;


import static org.mockito.ArgumentMatchers.anyString;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;


import com.threetaps.api.dto.UserRequest;
import com.threetaps.api.entity.enums.Belt;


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
        UserRequest request = new UserRequest(
            "Rafah",
            "rafah@gmail.com",
            Belt.BLUE,
            "123456",
            "21999999999",
            LocalDate.of(2001, 2, 8),
            UUID.randomUUID(),
            0
        );
        assertThrows(EmailAlreadyRegisteredException.class, () -> userService.register(request));
    }
    
}
