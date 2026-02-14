package com.virtusa.account_service.Service;

import com.virtusa.account_service.Entity.AccountTransactions;

import java.time.LocalDate;
import java.util.List;

public interface AccountTxnService {
    List<AccountTransactions> getAccountsTransaction(Long accountId);
    public List<AccountTransactions> getTransactionsByDate(Long accountId, LocalDate transactionDate);
    public List<AccountTransactions> getTransactionsByDateRange(Long accountId, LocalDate startDate, LocalDate endDate);
}
