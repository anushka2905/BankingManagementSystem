package com.example.paul.services;

import com.example.paul.models.Account;
import com.example.paul.repositories.AccountRepository;
import com.example.paul.repositories.TransactionRepository;
import com.example.paul.utils.CodeGenerator;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    /**
     * Fetch an account by sort code and account number.
     * Includes transaction history for dashboard view.
     *
     * @param sortCode       the bank sort code
     * @param accountNumber  the account number
     * @return Account with recent transactions or null if not found
     */
    public Account getAccount(String sortCode, String accountNumber) {
        Optional<Account> account = accountRepository
                .findBySortCodeAndAccountNumber(sortCode, accountNumber);

        account.ifPresent(value ->
                value.setTransactions(transactionRepository
                        .findBySourceAccountIdOrderByInitiationDateDesc(value.getId())));

        return account.orElse(null);
    }

    /**
     * Fetch an account by account number only (used for deposit or withdraw).
     *
     * @param accountNumber the account number
     * @return Account or null if not found
     */
    public Account getAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber).orElse(null);
    }

    /**
     * Create a new bank account for a user.
     * Automatically generates unique sort code and account number.
     *
     * @param bankName  bank name
     * @param ownerName account owner name
     * @return created Account
     */
    public Account createAccount(String bankName, String ownerName) {
        CodeGenerator codeGenerator = new CodeGenerator();

        // Check if owner already has an account
        boolean exists = accountRepository
                .findByOwnerNameIgnoreCase(ownerName)
                .stream()
                .findFirst()
                .isPresent();

        if (exists) {
            throw new IllegalStateException("Account already exists for owner: " + ownerName);
        }

        Account newAccount = new Account(
                bankName,
                ownerName,
                codeGenerator.generateSortCode(),
                codeGenerator.generateAccountNumber(),
                0.00
        );

        return accountRepository.save(newAccount);
    }
}
