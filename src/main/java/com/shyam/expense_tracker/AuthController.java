package com.shyam.expense_tracker;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AuthController {

    private final AppUserRepository repository;
    private final PasswordEncoder encoder;

    public AuthController(AppUserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    record RegisterRequest(@NotBlank String username,
                           @NotBlank @Size(min = 8, max = 72) String password) {}

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        if (repository.findByUsername(request.username()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        repository.save(user);
        return "User registered";
    }
}