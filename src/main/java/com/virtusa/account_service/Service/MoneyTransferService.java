package com.virtusa.account_service.Service;

import com.virtusa.account_service.Dto.TransferRequest;

public interface MoneyTransferService {
    public String initiateTransfer(TransferRequest request);
}
