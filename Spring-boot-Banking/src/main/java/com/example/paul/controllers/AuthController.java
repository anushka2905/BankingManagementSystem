package com.example.paul.controllers;

import com.example.paul.models.Account;
import com.example.paul.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/accounts")
public class AuthController {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Account loginRequest) {
        Optional<Account> accountOpt = accountRepository.findBySortCodeAndAccountNumber(
                loginRequest.getSortCode(), loginRequest.getAccountNumber());

        if (accountOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Account not found");
        }

        Account account = accountOpt.get();

        // Validate password (if you later add one)
        if (account.getPassword() == null || account.getPassword().isEmpty()) {
            return ResponseEntity.ok(account); // TEMPORARY: bypass password for testing
        }

        return ResponseEntity.ok(account);
    }
}
