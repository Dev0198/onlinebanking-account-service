package com.virtusa.account_service.Controller;

import com.virtusa.account_service.Dto.AccountDto;
import com.virtusa.account_service.Entity.Account;
import com.virtusa.account_service.Entity.AccountTransactions;
import com.virtusa.account_service.Service.AccountService;
import com.virtusa.account_service.Service.AccountTxnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import com.virtusa.account_service.Exception.AccountAlreadyExistException;
import java.net.http.HttpHeaders;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ACC")
public class AccountController {
    @Autowired
    AccountService accountService;

    @Autowired
    AccountTxnService accountTxnService;
    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/addAccount")
    public ResponseEntity<?> addNewAccount(@RequestBody AccountDto accountDto) throws AccountAlreadyExistException {
        try{

            Account newAccount=accountService.addNewAccount(accountDto);
            return new ResponseEntity<String>("Account successfully created with customer Id: "+newAccount.getCustomerId() + " and AccountNumber: "+newAccount.getAccountNumber(), HttpStatus.CREATED);

        } catch (AccountAlreadyExistException e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.CONFLICT);
        }

    }


    @GetMapping("/viewAllaccountsTxn/{accountId}")
    public ResponseEntity<?> getCustomerAccountsTransaction(@PathVariable Long accountId) {
        try{
            List<AccountTransactions> accountstxn = accountTxnService.getAccountsTransaction(accountId); // Fetch all Customers
            if (accountstxn.isEmpty()) {
                return new ResponseEntity<>("No transaction found.", HttpStatus.NOT_FOUND);
            }
            return ResponseEntity.ok(accountstxn);
        } catch (RuntimeException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }
    }


    @GetMapping("/viewAllaccounts/{customerId}")
    public ResponseEntity<?> getCustomerAccounts(@PathVariable Long customerId) {
       try{
        String url = "http://localhost:8080/api/v1/auth/checkProfile/" + customerId;
        String status = restTemplate.getForObject(url, String.class);

        if (status.equals("updated_profile")) {
            List<Account> accounts = accountService.getAccountsByCustomerId(customerId); // Fetch all Customers
            if (accounts.isEmpty()) {
                return new ResponseEntity<>("No customer found.", HttpStatus.NOT_FOUND);
            }
            return ResponseEntity.ok(accounts);
        } else {
            return ResponseEntity.ok("Profile not updated. Please update your profile.");
        }
       } catch (RuntimeException e) {
           return ResponseEntity.status(401).body(e.getMessage());
       }
    }

    // Endpoint for searching transactions by a specific date
    @GetMapping("/accounts/{accountId}/transactions/date")
    public List<AccountTransactions> getTransactionsByDate(
            @PathVariable Long accountId,
            @RequestParam("date") String date) {
        LocalDate transactionDate = LocalDate.parse(date);  // Convert string to LocalDate
        return accountTxnService.getTransactionsByDate(accountId, transactionDate);
    }

    // Endpoint for searching transactions by a date range
    @GetMapping("/accounts/{accountId}/transactions/daterange")
    public List<AccountTransactions> getTransactionsByDateRange(
            @PathVariable Long accountId,
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate) {
        LocalDate start = LocalDate.parse(startDate.trim());
        LocalDate end = LocalDate.parse(endDate.trim());
        return accountTxnService.getTransactionsByDateRange(accountId, start, end);
    }

    @GetMapping("/account/{accountId}")
    public Account getAccountDetails(@PathVariable Long accountId) {
        return accountService.getAccountByAccountId(accountId);

    }
}
