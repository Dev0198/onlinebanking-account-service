package com.virtusa.account_service.Dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Beneficiary {
    private Long beneficiaryId;
    private String beneficiaryName;
    private String beneficiaryBankName;
    private String beneficiaryAccountNumber;
    private String accountType;
    private String ifscCode;
    private String beneficiaryAddress;
    private String contactDetails;
    private String relationshipToCustomer;
    private Long customerId;
    private String approvalStatus;
    private String beneficiaryEmail;
    private String managerComment;
    private Boolean isDeleted = false;
}
