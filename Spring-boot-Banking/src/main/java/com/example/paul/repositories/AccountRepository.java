package com.example.paul.repositories;

import com.example.paul.models.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository; // ✅ import this

import java.util.List;
import java.util.Optional;

@Repository  // ✅ Add this
public interface AccountRepository extends JpaRepository<Account, Long> {

	Optional<Account> findBySortCodeAndAccountNumber(String sortCode, String accountNumber);

	
    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByOwnerNameIgnoreCase(String ownerName);
    
    Optional<Account> findByOwnerName(String ownerName);

    @Query("SELECT COUNT(a) FROM Account a")
    long countAllAccounts();
}
