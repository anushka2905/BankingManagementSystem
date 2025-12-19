package com.example.paul.controllers;

import com.example.paul.constants.ACTION;
import com.example.paul.models.Account;
import com.example.paul.models.Transaction;
import com.example.paul.services.AccountService;
import com.example.paul.services.TransactionService;
import com.example.paul.utils.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("api/v1")
public class TransactionRestController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    @Autowired
    public TransactionRestController(AccountService accountService,
                                     TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    // ---------------- TRANSFER ----------------
    @PostMapping("/transactions")
    public ResponseEntity<?> makeTransfer(@Valid @RequestBody TransactionInput input) {

        boolean ok = transactionService.makeTransfer(input);

        if (!ok) {
            return new ResponseEntity<>("Transfer failed", HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
    }

    // ---------------- DEPOSIT ----------------
    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@Valid @RequestBody DepositInput input) {

        Account acc = accountService.getAccount(input.getSortCode(), input.getTargetAccountNo());

        if (acc == null) {
            return new ResponseEntity<>("Account not found", HttpStatus.BAD_REQUEST);
        }

        transactionService.deposit(acc, input.getAmount());
        return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
    }

    // ---------------- WITHDRAW ----------------
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@Valid @RequestBody WithdrawInput input) {

        Account acc = accountService.getAccount(input.getSortCode(), input.getAccountNumber());

        if (acc == null) {
            return new ResponseEntity<>("Account not found", HttpStatus.BAD_REQUEST);
        }

        if (acc.getCurrentBalance() < input.getAmount()) {
            return new ResponseEntity<>("Insufficient balance", HttpStatus.BAD_REQUEST);
        }

        transactionService.withdraw(acc, input.getAmount());
        return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
    }

    // ---------------- HISTORY ----------------
    @GetMapping("/transactions/{sortCode}/{accountNumber}")
    public ResponseEntity<?> history(@PathVariable String sortCode,
                                     @PathVariable String accountNumber) {

        List<Transaction> list = transactionService.getTransactionsForAccount(sortCode, accountNumber);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @GetMapping("/transactions/recent/{sortCode}/{accountNumber}")
    public ResponseEntity<?> recent(@PathVariable String sortCode,
                                    @PathVariable String accountNumber) {

        List<Transaction> list = transactionService.getLastThree(sortCode, accountNumber);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

}
