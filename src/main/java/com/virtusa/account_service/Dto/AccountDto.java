package com.virtusa.account_service.Dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AccountDto {
    private String userName;
    private Long customerId;
    private Long accountNumber;
    private String accountType;
    private Double balance;
    private String currency;
    private String branchCode;
    private LocalDate dateOpened;
    private String status;
    private Long minimumBalance;
    private Long overdraftLimit;
    private LocalDate createdAt;
    private LocalDate updatedAt;;
    private LocalDate closedAt;
}
