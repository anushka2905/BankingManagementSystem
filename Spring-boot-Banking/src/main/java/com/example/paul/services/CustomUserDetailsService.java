package com.example.paul.services;

import com.example.paul.models.Account;
import com.example.paul.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String combinedKey) throws UsernameNotFoundException {
        // combinedKey format: sortCode|accountNumber
        String[] parts = combinedKey.split("\\|");
        if (parts.length != 2) {
            throw new UsernameNotFoundException("Invalid login format. Expected sortCode|accountNumber");
        }

        String sortCode = parts[0];
        String accountNumber = parts[1];

        Account account = accountRepository.findBySortCodeAndAccountNumber(sortCode, accountNumber)
                .orElseThrow(() -> new UsernameNotFoundException("No account found for given Sort Code and Account Number"));

        return new User(
                account.getSortCode() + "|" + account.getAccountNumber(),
                account.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + account.getRole()))
        );
    }
}
