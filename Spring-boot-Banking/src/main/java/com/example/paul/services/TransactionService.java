package com.example.paul.services;

import com.example.paul.constants.ACTION;
import com.example.paul.models.Account;
import com.example.paul.models.Transaction;
import com.example.paul.repositories.AccountRepository;
import com.example.paul.repositories.TransactionRepository;
import com.example.paul.utils.TransactionInput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository,
                              TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    // -------------------- TRANSFER ------------------------
    @Transactional
    public boolean makeTransfer(TransactionInput input) {

        Optional<Account> senderOpt =
                accountRepository.findBySortCodeAndAccountNumber(
                        input.getSourceAccount().getSortCode(),
                        input.getSourceAccount().getAccountNumber()
                );

        Optional<Account> receiverOpt =
        	    accountRepository.findByAccountNumber(input.getTargetAccount().getAccountNumber());


        if (senderOpt.isEmpty() || receiverOpt.isEmpty()) return false;

        Account sender = senderOpt.get();
        Account receiver = receiverOpt.get();

        if (sender.getCurrentBalance() < input.getAmount()) return false;

        // Update balances
        sender.setCurrentBalance(sender.getCurrentBalance() - input.getAmount());
        receiver.setCurrentBalance(receiver.getCurrentBalance() + input.getAmount());

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // Create transaction
        Transaction tx = new Transaction();
        tx.setSourceAccountId(sender.getId());
        tx.setTargetAccountId(receiver.getId());
        tx.setAmount(input.getAmount());
        tx.setReference(input.getReference());
        tx.setTargetOwnerName(receiver.getOwnerName());
        tx.setLatitude(input.getLatitude());
        tx.setLongitude(input.getLongitude());
        tx.setInitiationDate(LocalDateTime.now());
        tx.setCompletionDate(LocalDateTime.now());

        transactionRepository.save(tx);

        return true;
    }

    // -------------------- DEPOSIT ------------------------
    @Transactional
    public void deposit(Account acc, double amount) {

        acc.setCurrentBalance(acc.getCurrentBalance() + amount);
        accountRepository.save(acc);

        Transaction tx = new Transaction();
        tx.setSourceAccountId(null); // Deposit has no sender
        tx.setTargetAccountId(acc.getId());
        tx.setAmount(amount);
        tx.setReference("Deposit");
        tx.setInitiationDate(LocalDateTime.now());
        tx.setCompletionDate(LocalDateTime.now());

        transactionRepository.save(tx);
    }

    // -------------------- WITHDRAW ------------------------
    @Transactional
    public void withdraw(Account acc, double amount) {

        acc.setCurrentBalance(acc.getCurrentBalance() - amount);
        accountRepository.save(acc);

        Transaction tx = new Transaction();
        tx.setSourceAccountId(acc.getId());
        tx.setTargetAccountId(null);
        tx.setAmount(amount);
        tx.setReference("Withdraw");
        tx.setInitiationDate(LocalDateTime.now());
        tx.setCompletionDate(LocalDateTime.now());

        transactionRepository.save(tx);
    }

    // -------------------- HISTORY ------------------------
    public List<Transaction> getTransactionsForAccount(String sortCode, String accountNumber) {

        Optional<Account> account =
                accountRepository.findBySortCodeAndAccountNumber(sortCode, accountNumber);

        if (account.isEmpty()) return List.of();

        Long id = account.get().getId();

        return transactionRepository.findByAccountId(id);
    }
    
    public List<Transaction> getLastThree(String sortCode, String accountNumber) {

        Optional<Account> acc =
                accountRepository.findBySortCodeAndAccountNumber(sortCode, accountNumber);

        if (acc.isEmpty()) return List.of();

        return transactionRepository.findLast3(acc.get().getId());
    }

}
