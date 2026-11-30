package com.test1.gestione_ordini.service;

import com.test1.gestione_ordini.dto.request.RegisterRequest;
import com.test1.gestione_ordini.dto.response.UserResponse;
import com.test1.gestione_ordini.entity.UserAccount;
import com.test1.gestione_ordini.repository.UserAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RegistrationService {

    private final UserAccountRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            UserAccountRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username già utilizzato"
            );
        }

        UserAccount user = new UserAccount(
                request.username(),
                passwordEncoder.encode(request.password()),
                "USER"
        );

        UserAccount savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getUsername(),
                savedUser.getRole()
        );
    }
}