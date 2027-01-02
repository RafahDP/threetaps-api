package com.threetaps.api.service;



import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.threetaps.api.dto.UserRequest;
import com.threetaps.api.entity.enums.Belt;
import com.threetaps.api.exceptions.EmailAlreadyRegisteredException;
import com.threetaps.api.exceptions.ResourceNotFoundException;
import com.threetaps.api.mapper.UserMapper;
import com.threetaps.api.repository.AcademyRepository;
import com.threetaps.api.repository.UserRepository;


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
    @Test
    void deveLancarExcecaoQuandoAcademiaNaoExiste() {
        // 1. ensina o academyRepository: findById de qualquer UUID -> Optional.empty()
        when( academyRepository.findById(any(UUID.class))).thenReturn( Optional.empty());
        // 2. monta o UserRequest igual ao teste anterior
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
        // 3. assertThrows esperando ResourceNotFoundException ao chamar register
        assertThrows( ResourceNotFoundException.class,() -> userService.register(request));
    }
    
}
