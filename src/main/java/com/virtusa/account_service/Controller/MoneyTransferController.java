package com.virtusa.account_service.Controller;

import com.virtusa.account_service.Dto.TransferRequest;
import com.virtusa.account_service.Service.MoneyTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfer")
public class MoneyTransferController {

    @Autowired
    private MoneyTransferService transferService;

    @PostMapping("/initiate")
    public ResponseEntity<String> transferMoney(@RequestBody TransferRequest transferRequest) {
        String message = transferService.initiateTransfer(transferRequest);
        return ResponseEntity.ok(message);
    }





















}
