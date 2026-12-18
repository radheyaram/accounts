package com.example.accounts.customer.service.Impl;

import com.example.accounts.common.exception.custom.CustomerAlreadyExistsException;
import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.dto.ResponseCustomerDto;
import com.example.accounts.customer.entity.Customer;
import com.example.accounts.customer.mapper.CustomerMapper;
import com.example.accounts.customer.repository.CustomerRepository;
import com.example.accounts.customer.service.ICustomerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CustomerServiceImpl implements ICustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public ResponseCustomerDto createCustomer(RequestCustomerDto requestCustomerDto) {
        if(customerRepository.findByMobileNumber(requestCustomerDto.mobileNumber()).isPresent()) {
            throw  new CustomerAlreadyExistsException("user already exist with mobileNumber :"+requestCustomerDto.mobileNumber());
        }
        Customer customer = CustomerMapper.transformDtoToCustomerEntity(requestCustomerDto, new Customer());
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.transformCustomerEntityToDto(savedCustomer);
    }
}
