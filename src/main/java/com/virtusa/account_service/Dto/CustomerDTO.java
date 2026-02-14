package com.virtusa.account_service.Dto;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CustomerDTO {
    private Long customerId;
    private String firstName;
    private String lastName;
    private String emailId;
    private String mobileNumber;
    private String userName;
    private String password;
    private LocalDate dateOfBirth;
    private LocalDate registrationDate;
    private String loggedin;
}
