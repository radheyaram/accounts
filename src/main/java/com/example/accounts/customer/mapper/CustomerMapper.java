package com.example.accounts.customer.mapper;

import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.dto.ResponseCustomerDto;
import com.example.accounts.customer.entity.Customer;
import org.springframework.beans.BeanUtils;

public class CustomerMapper {

    private CustomerMapper() {
    }

    public static Customer transformDtoToCustomerEntity(RequestCustomerDto requestCustomerDto, Customer customer) {
        BeanUtils.copyProperties(requestCustomerDto, customer);
        return customer;
    }

    public static ResponseCustomerDto transformCustomerEntityToDto(Customer savedCustomer) {
        return new ResponseCustomerDto(savedCustomer.getCustomerId(),
                savedCustomer.getName(), savedCustomer.getEmail(), savedCustomer.getMobileNumber());
    }


}
