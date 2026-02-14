package com.virtusa.account_service.Service.ServiceImpl;

import com.virtusa.account_service.Dto.Beneficiary;
import com.virtusa.account_service.Dto.TransferRequest;
import com.virtusa.account_service.Entity.Account;
import com.virtusa.account_service.Entity.AccountTransactions;
import com.virtusa.account_service.Repository.AccountRepository;
import com.virtusa.account_service.Repository.AccountTransactionRepository;
import com.virtusa.account_service.Service.BeneficiariesServiceClient;
import com.virtusa.account_service.Service.MoneyTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MoneyTransferServiceImpl implements MoneyTransferService {
    private final AccountRepository accountRepository;
    private final BeneficiariesServiceClient beneficiariesServiceClient;
    private final AccountTransactionRepository accountTransactionRepository;


    @Override
    public String initiateTransfer(TransferRequest request) {
        // Fetch customer account
        Account accountTo = accountRepository.findByAccountNumber(request.getAccountNoTo())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        Account accountaFrom = accountRepository.findByAccountNumber(request.getAccountNoFrom())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Validate balance
        if (accountaFrom.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        // Fetch beneficiary
        Beneficiary beneficiary = beneficiariesServiceClient.getPendingBeneficiary(request.getBeneficiaryId());
        if(beneficiary ==null){
            throw new RuntimeException("Beneficiary not found");
        }

        // Perform transfer
        double newBalance = accountTo.getBalance() + request.getAmount();
        accountTo.setBalance(newBalance);
        accountRepository.save(accountTo);

        // Perform transfer1
        double newBalance1 = accountaFrom.getBalance() - request.getAmount();
        accountaFrom.setBalance(newBalance1);
        accountRepository.save(accountaFrom);

        // Record transaction
        AccountTransactions transaction = new AccountTransactions();
        transaction.setAccountId(accountaFrom.getAccountId());
        transaction.setBeneficiaryId(request.getBeneficiaryId());
        transaction.setTransactionType("TRANSFER");
        transaction.setTransferMode(request.getTransferMode());
        transaction.setTransactionDate(LocalDate.now());
        transaction.setAmount(request.getAmount());
        transaction.setBalanceAfterTransaction(newBalance);
        transaction.setCreditorDepositorAccountId(accountaFrom.getAccountId());
        transaction.setCreditorDepositorBank(accountaFrom.getBranchCode());
        transaction.setCreditorDepositorName(accountaFrom.getUserName());
        accountTransactionRepository.save(transaction);

        //update
        AccountTransactions transaction1 = new AccountTransactions();
        transaction.setAccountId(accountTo.getAccountId());
        transaction.setBeneficiaryId(request.getBeneficiaryId());
        transaction.setTransactionType("TRANSFER");
        transaction.setTransferMode(request.getTransferMode());
        transaction.setTransactionDate(LocalDate.now());
        transaction.setAmount(request.getAmount());
        transaction.setBalanceAfterTransaction(newBalance1);
        transaction.setCreditorDepositorAccountId(accountTo.getAccountId());
        transaction.setCreditorDepositorBank(accountTo.getBranchCode());
        transaction.setCreditorDepositorName(accountTo.getUserName());
        accountTransactionRepository.save(transaction);

        return "Money transfer successful!";
    }
}
