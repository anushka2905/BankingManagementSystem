package com.example.paul.repositories;

import com.example.paul.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Fetch all transactions for a specific account (by ID)
    List<Transaction> findBySourceAccountIdOrderByInitiationDateDesc(long id);

    // Optional: Fetch limited number of recent transactions (e.g., last 5)
    @Query("SELECT t FROM Transaction t ORDER BY t.initiationDate DESC")
    List<Transaction> findRecentTransactions();

    // Fetch transactions for a given target account (useful for transfers)
    List<Transaction> findByTargetAccountIdOrderByInitiationDateDesc(long targetAccountId);
    
    @Query("SELECT t FROM Transaction t " +
            "WHERE t.sourceAccountId = :accountId OR t.targetAccountId = :accountId " +
            "ORDER BY t.initiationDate DESC")
     List<Transaction> findByAccountId(@Param("accountId") Long accountId);

    // Count all transactions (for system stats)
    @Query("SELECT COUNT(t) FROM Transaction t")
    long countAllTransactions();
    
    List<Transaction> findBySourceAccountIdOrTargetAccountIdOrderByInitiationDateDesc(long sourceId, long targetId);
    
    @Query(value = "SELECT * FROM transaction " +
            "WHERE source_account_id = :id OR target_account_id = :id " +
            "ORDER BY initiation_date DESC LIMIT 3",
            nativeQuery = true)
    List<Transaction> findLast3(@Param("id") Long accountId);

}
