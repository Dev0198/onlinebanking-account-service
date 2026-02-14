package com.virtusa.account_service.Service;

import com.virtusa.account_service.Dto.Beneficiary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class BeneficiariesServiceClient {
    @Autowired
    private RestTemplate restTemplate;

    public Beneficiary getPendingBeneficiary(Long beneficiary_id) {
        String url = "http://localhost:8082/api/BNF/beneficiary/"+beneficiary_id;
        //String url = "http://localhost:8091/api/BNF/beneficiary/"+beneficiary_id;
        return restTemplate.getForObject(url, Beneficiary.class);
    }
}
