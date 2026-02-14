package com.virtusa.account_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "account")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long accountId = 100L;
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
