package com.example.accounts.account.service.Impl;

import com.example.accounts.account.dto.RequestAccountDto;
import com.example.accounts.account.dto.ResponseAccountDto;
import com.example.accounts.account.entity.Account;
import com.example.accounts.account.mapper.AccountMapper;
import com.example.accounts.account.repository.AccountRepository;
import com.example.accounts.account.service.IAccountService;
import com.example.accounts.common.constants.AccountConstants;
import com.example.accounts.common.exception.custom.AccountAlreadyExistsException;
import com.example.accounts.common.exception.custom.AccountNotFoundException;
import com.example.accounts.common.exception.custom.CustomerNotFoundException;
import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.entity.Customer;
import com.example.accounts.customer.mapper.CustomerMapper;
import com.example.accounts.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountServiceImpl implements IAccountService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public boolean createAccount(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(
                "Customer not found with ID: " + customerId
        ));
        if (accountRepository.existsByCustomerIdAndAccountType(customer.getCustomerId(), AccountConstants.SAVINGS)) {
            throw new AccountAlreadyExistsException("Customer already has a SAVINGS account");
        }
        Account newAccount = this.createNewAccount(customer);
        Account savedAccount = accountRepository.save(newAccount);
        return savedAccount.getAccountId() != null;
    }

    @Override
    public ResponseAccountDto fetchAccountDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(() -> new CustomerNotFoundException("Customer does not exist with mobile number: " + mobileNumber));
        Account account = accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(() -> new AccountNotFoundException("Account does not exist with customer ID: " + customer.getCustomerId()));
        return AccountMapper.transformAccountEntityToDto(account, CustomerMapper.transformCustomerEntityToDto(customer));
    }

    @Override
    @Transactional
    public boolean updateAccountDetails(RequestAccountDto requestAccountDto) {
        boolean isUpdated = false;
        if (requestAccountDto.accountNumber() != null) {
            RequestCustomerDto requestCustomerDto = requestAccountDto.customerDto();
            Account fetchedAccount = accountRepository.findByAccountNumber(requestAccountDto.accountNumber()).orElseThrow(() -> new AccountNotFoundException("Account does not exist with account number: " + requestAccountDto.accountNumber()));
            Account account = AccountMapper.transformDtoToAccount(requestAccountDto, fetchedAccount);
            accountRepository.save(account);
            Long customerId = fetchedAccount.getCustomerId();
            Customer fetchedCustomer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer does not exist with customer ID: " + customerId));
            Customer customer = CustomerMapper.transformDtoToCustomerEntity(requestCustomerDto, fetchedCustomer);
            customerRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    @Transactional
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(() -> new CustomerNotFoundException("Customer does not exist with mobile number: " + mobileNumber));
        Account account = accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(() -> new CustomerNotFoundException("Customer does not exist with mobile number: " + mobileNumber));
        accountRepository.deleteByCustomerId(account.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }

    private Account createNewAccount(Customer customer) {
        Account newAccount = new Account();
        String account_number = String.valueOf(1000000000L + new Random().nextInt(900000000));
        newAccount.setAccountNumber(account_number);
        newAccount.setCustomerId(customer.getCustomerId());
        newAccount.setAccountType(AccountConstants.SAVINGS);
        newAccount.setBranchAddress(AccountConstants.BRANCH_ADDRESS);
        return newAccount;
    }
}
