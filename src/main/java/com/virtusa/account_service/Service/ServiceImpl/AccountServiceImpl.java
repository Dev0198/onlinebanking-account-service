package com.virtusa.account_service.Service.ServiceImpl;

import com.virtusa.account_service.Dto.AccountDto;
import com.virtusa.account_service.Dto.CustomerDTO;
import com.virtusa.account_service.Entity.Account;
import com.virtusa.account_service.Entity.AccountTransactions;
import com.virtusa.account_service.Exception.AccountAlreadyExistException;
import com.virtusa.account_service.Repository.AccountRepository;
import com.virtusa.account_service.Repository.AccountTransactionRepository;
import com.virtusa.account_service.Service.AccountService;
import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<Account> getAccountsByCustomerId(Long customerId) {
        return accountRepository.findByCustomerId(customerId);
    }

    @Override
    public Account getAccountByAccountId(Long accountId) {
        return accountRepository.findByAccountId(accountId).orElse(null);
    }

    @Override
    public Account addNewAccount(AccountDto accountDto) throws AccountAlreadyExistException {
        Account newAccount = null;
            try {
                Account newaccount = new Account();
                newaccount.setUserName(accountDto.getUserName());
                newaccount.setCustomerId(accountDto.getCustomerId());
                newaccount.setAccountNumber(generateAccountNumber());
                newaccount.setAccountType(accountDto.getAccountType());
                newaccount.setBalance(accountDto.getBalance());
                newaccount.setCurrency(accountDto.getCurrency());
                newaccount.setBranchCode(accountDto.getBranchCode());
                newaccount.setDateOpened(accountDto.getDateOpened());
                newaccount.setStatus("Active");
                newaccount.setMinimumBalance(accountDto.getMinimumBalance());
                newaccount.setOverdraftLimit(accountDto.getOverdraftLimit());
                newaccount.setCreatedAt(accountDto.getCreatedAt());
                newaccount.setUpdatedAt(LocalDate.now());
                newaccount.setClosedAt(accountDto.getClosedAt());
                return accountRepository.save(newaccount);
            } catch (DataIntegrityViolationException e) {
                throw new RuntimeException("Database error: Could not save account.", e);
            }

    }

    public static Long generateAccountNumber() {
        // Generate a random 12-digit Account number
        return (long) (Math.random() * 9_000_000_000_000L) + 1_000_000_000_000L;
    }


}
