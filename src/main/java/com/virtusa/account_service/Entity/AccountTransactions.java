package com.virtusa.account_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "account_transactions")
public class AccountTransactions {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long transactionId = 100L;
    private Long beneficiaryId;
    private Long accountId;
    private String transactionType;
    private String transferMode;
    private LocalDate transactionDate;
    private Double amount;
    private Double balanceAfterTransaction;
    private String creditorDepositorName;
    private String creditorDepositorBank;
    private Long creditorDepositorAccountId;
}
