package com.virtusa.account_service.Repository;

import com.virtusa.account_service.Entity.Account;
import com.virtusa.account_service.Entity.AccountTransactions;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AccountTransactionRepository extends JpaRepository<AccountTransactions,Long> {
    List<AccountTransactions> findByAccountId(Long accountId);

    @Query("SELECT t FROM AccountTransactions t WHERE t.accountId = :accountId ORDER BY t.transactionDate DESC")
    List<AccountTransactions> findLast10Transactions(@Param("accountId") Long accountId, PageRequest pageRequest);

    // Find transactions for a specific account on a specific date
    @Query("SELECT t FROM AccountTransactions t WHERE t.accountId = :accountId AND t.transactionDate = :transactionDate")
    List<AccountTransactions> findTransactionsByDate(@Param("accountId") Long accountId, @Param("transactionDate") LocalDate transactionDate);

    // Find transactions for a specific account within a date range
    @Query("SELECT t FROM AccountTransactions t WHERE t.accountId = :accountId AND t.transactionDate BETWEEN :startDate AND :endDate")
    List<AccountTransactions> findTransactionsByDateRange(@Param("accountId") Long accountId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);


}
