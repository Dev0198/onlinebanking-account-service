package com.virtusa.account_service.Exception;

public class AccountAlreadyExistException extends  Exception{
    public AccountAlreadyExistException(String message){
        super(message);
    }
}
