package com.virtusa.account_service.Service.ServiceImpl;

import com.virtusa.account_service.Entity.AccountTransactions;
import com.virtusa.account_service.Repository.AccountRepository;
import com.virtusa.account_service.Repository.AccountTransactionRepository;
import com.virtusa.account_service.Service.AccountTxnService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountTxnServiceImpl implements AccountTxnService {
    private final AccountTransactionRepository accountTransactionRepository;

    @Override
    public List<AccountTransactions> getAccountsTransaction(Long accountId) {
        PageRequest pageRequest = PageRequest.of(0, 10);
        return accountTransactionRepository.findLast10Transactions(accountId,pageRequest);
    }

    public List<AccountTransactions> getTransactionsByDate(Long accountId, LocalDate transactionDate) {
        return accountTransactionRepository.findTransactionsByDate(accountId, transactionDate);
    }

    // Get transactions within a date range
    public List<AccountTransactions> getTransactionsByDateRange(Long accountId, LocalDate startDate, LocalDate endDate) {
        return accountTransactionRepository.findTransactionsByDateRange(accountId, startDate, endDate);
    }
}
