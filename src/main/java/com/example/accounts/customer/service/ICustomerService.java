package com.example.accounts.customer.service;

import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.dto.ResponseCustomerDto;

public interface ICustomerService {

    ResponseCustomerDto createCustomer(RequestCustomerDto requestCustomerDto);

}
