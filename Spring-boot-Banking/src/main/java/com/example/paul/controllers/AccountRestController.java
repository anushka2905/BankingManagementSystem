package com.example.paul.controllers;

import com.example.paul.constants.constants;
import com.example.paul.models.Account;
import com.example.paul.repositories.AccountRepository;
import com.example.paul.services.AccountService;
import com.example.paul.utils.AccountInput;
import com.example.paul.utils.CreateAccountInput;
import com.example.paul.utils.InputValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.*;

/**
 * REST Controller for Account operations
 * Handles login, account creation, lookup, and admin management
 */
@RestController
@RequestMapping("api/v1")
public class AccountRestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AccountRestController.class);

    private final AccountService accountService;
    private final AccountRepository accountRepository;

    @Autowired
    public AccountRestController(AccountService accountService, AccountRepository accountRepository) {
        this.accountService = accountService;
        this.accountRepository = accountRepository;
    }

    // ======================================
    // ✅ LOGIN (by sort code + account number)
    // ======================================
    @PostMapping(
            value = "/accounts/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> login(@Valid @RequestBody AccountInput accountInput) {
        LOGGER.info("🔐 Login attempt: sortCode={} accountNumber={}",
                accountInput.getSortCode(), accountInput.getAccountNumber());

        if (!InputValidator.isSearchCriteriaValid(accountInput)) {
            return ResponseEntity.badRequest().body(constants.INVALID_SEARCH_CRITERIA);
        }

        Account account = accountService.getAccount(
                accountInput.getSortCode(),
                accountInput.getAccountNumber()
        );

        if (account == null) {
            LOGGER.warn("❌ No account found for sortCode={} and accountNumber={}",
                    accountInput.getSortCode(), accountInput.getAccountNumber());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", constants.NO_ACCOUNT_FOUND));
        }

        // ✅ Assign proper role format
        String role = account.getRole();
        if (role == null || role.isBlank()) {
            if (account.getOwnerName().equalsIgnoreCase("admin")) {
                role = "ROLE_ADMIN";
            } else {
                role = "ROLE_USER";
            }
            account.setRole(role);
            accountRepository.save(account); // persist role in DB
        }

        LOGGER.info("✅ Login successful for {} with role {}", account.getOwnerName(), role);

        // ✅ Send clean response for frontend
        Map<String, Object> response = new HashMap<>();
        response.put("accountNumber", account.getAccountNumber());
        response.put("bankName", account.getBankName());
        response.put("ownerName", account.getOwnerName());
        response.put("currentBalance", account.getCurrentBalance());
        response.put("role", role);

        return ResponseEntity.ok(response);
    }

    // ======================================
    // ✅ CHECK ACCOUNT BALANCE
    // ======================================
    @PostMapping(
            value = "/accounts",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> checkAccountBalance(@Valid @RequestBody AccountInput accountInput) {
        LOGGER.info("💰 Balance check for sortCode={} and accountNumber={}",
                accountInput.getSortCode(), accountInput.getAccountNumber());

        if (!InputValidator.isSearchCriteriaValid(accountInput)) {
            return ResponseEntity.badRequest().body(constants.INVALID_SEARCH_CRITERIA);
        }

        Account account = accountService.getAccount(
                accountInput.getSortCode(),
                accountInput.getAccountNumber()
        );

        if (account == null) {
            LOGGER.warn("❌ Account not found for sortCode={} accountNumber={}",
                    accountInput.getSortCode(), accountInput.getAccountNumber());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", constants.NO_ACCOUNT_FOUND));
        }

        LOGGER.info("✅ Account found: {}", account.getOwnerName());
        return ResponseEntity.ok(account);
    }

    // ======================================
    // ✅ CREATE ACCOUNT (Register)
    // ======================================
    @PutMapping(
            value = "/accounts",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> createAccount(@Valid @RequestBody CreateAccountInput createAccountInput) {
        LOGGER.info("🆕 Account creation attempt: {}", createAccountInput);

        if (createAccountInput.getBankName() == null || createAccountInput.getOwnerName() == null
                || createAccountInput.getBankName().isBlank() || createAccountInput.getOwnerName().isBlank()) {
            return ResponseEntity.badRequest().body(constants.INVALID_SEARCH_CRITERIA);
        }

        try {
            Account account = accountService.createAccount(
                    createAccountInput.getBankName(),
                    createAccountInput.getOwnerName()
            );

            if (account != null) {
                // ✅ Default role assignment
                if (account.getOwnerName().equalsIgnoreCase("admin")) {
                    account.setRole("ROLE_ADMIN");
                } else {
                    account.setRole("ROLE_USER");
                }
                accountRepository.save(account);

                return ResponseEntity.status(HttpStatus.CREATED).body(account);
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(constants.CREATE_ACCOUNT_FAILED);
            }
        } catch (Exception e) {
            LOGGER.error("Error while creating account", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error while creating account: " + e.getMessage());
        }
    }

    // ======================================
    // ✅ GET ALL ACCOUNTS (Admin)
    // ======================================
    @GetMapping("/accounts/all")
    public ResponseEntity<List<Account>> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return ResponseEntity.ok(accounts);
    }

    // ======================================
    // ✅ DELETE ACCOUNT
    // ======================================
    @DeleteMapping("/accounts/delete/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
        if (!accountRepository.existsById(id)) {
            return ResponseEntity.status(404).body("Account not found.");
        }
        accountRepository.deleteById(id);
        return ResponseEntity.ok("Account deleted successfully.");
    }


    // ======================================
    // ✅ UPDATE ACCOUNT
    // ======================================
    @PatchMapping("/accounts/{id}")
    public ResponseEntity<?> updateAccount(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return accountRepository.findById(id)
                .map(account -> {
                    if (updates.containsKey("bankName")) account.setBankName((String) updates.get("bankName"));
                    if (updates.containsKey("ownerName")) account.setOwnerName((String) updates.get("ownerName"));
                    if (updates.containsKey("currentBalance")) {
                        Double newBalance = ((Number) updates.get("currentBalance")).doubleValue();
                        account.setCurrentBalance(newBalance);
                    }
                    accountRepository.save(account);
                    return ResponseEntity.ok("Account updated successfully");
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Account not found"));
    }

    // ======================================
    // ✅ VALIDATION EXCEPTIONS
    // ======================================
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
    
    @PutMapping("/accounts/update/{id}")
    public ResponseEntity<?> updateAccount(
            @PathVariable Long id,
            @RequestBody Account updated) {

        return accountRepository.findById(id)
                .map(acc -> {
                    if (updated.getBankName() != null)
                        acc.setBankName(updated.getBankName());

                    if (updated.getOwnerName() != null)
                        acc.setOwnerName(updated.getOwnerName());

                    acc.setCurrentBalance(updated.getCurrentBalance());


                    accountRepository.save(acc);
                    return ResponseEntity.ok("Updated");
                })
                .orElse(ResponseEntity.status(404).body("Not found"));
    }

}
