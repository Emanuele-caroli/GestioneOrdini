package com.test1.gestione_ordini.controller;

import com.test1.gestione_ordini.dto.request.RegisterRequest;
import com.test1.gestione_ordini.dto.response.UserResponse;
import com.test1.gestione_ordini.service.RegistrationService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private final RegistrationService registrationService;


    public AuthController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }


    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {


        UserResponse response = registrationService.register(request);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}