package com.example.accounts.account.service;

import com.example.accounts.account.dto.RequestAccountDto;
import com.example.accounts.account.dto.ResponseAccountDto;

public interface IAccountService {
   boolean createAccount(Long customerId);
   ResponseAccountDto fetchAccountDetails(String mobileNumber);
   boolean updateAccountDetails(RequestAccountDto requestAccountDto);
   boolean deleteAccount(String mobileNumber);
}
