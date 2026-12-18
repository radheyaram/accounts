package com.example.accounts.account.mapper;

import com.example.accounts.account.dto.RequestAccountDto;
import com.example.accounts.account.dto.ResponseAccountDto;
import com.example.accounts.account.entity.Account;
import com.example.accounts.customer.dto.ResponseCustomerDto;

public class AccountMapper {
    private  AccountMapper() {
    }

    public static ResponseAccountDto transformAccountEntityToDto(Account account, ResponseCustomerDto customerDto) {
        return new ResponseAccountDto(account.getAccountNumber(), account.getAccountType(), account.getBranchAddress(),customerDto);
    }

    public static Account transformDtoToAccount(RequestAccountDto requestAccountDto,Account account){
        account.setAccountNumber(account.getAccountNumber());
        account.setAccountType(account.getAccountType());
        account.setBranchAddress(account.getBranchAddress());
        return account ;
    }
}
