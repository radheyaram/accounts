package com.example.accounts.common.exception.custom;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String message) {

      super(message);
    }
}
