package com.virtusa.account_service.Service;

import com.virtusa.account_service.Dto.AccountDto;
import com.virtusa.account_service.Entity.Account;
import com.virtusa.account_service.Entity.AccountTransactions;
import com.virtusa.account_service.Exception.AccountAlreadyExistException;

import java.util.List;

public interface AccountService {
    public List<Account> getAccountsByCustomerId(Long customerId);
    public Account getAccountByAccountId(Long accountId);
    public Account addNewAccount(AccountDto accountDto) throws AccountAlreadyExistException;
}
