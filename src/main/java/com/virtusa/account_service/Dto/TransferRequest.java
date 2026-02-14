package com.virtusa.account_service.Dto;

import lombok.Data;

@Data
public class TransferRequest {
    private Long accountNoTo;
    private Long accountNoFrom;
    private Long beneficiaryId;
    private Double amount;
    private String transferMode;
}
