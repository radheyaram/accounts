package com.example.accounts.account.repository;

import com.example.accounts.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
   boolean existsByCustomerIdAndAccountType(Long customerId, String accountType);
  Optional<Account> findByCustomerId(Long customerId);
  Optional<Account> findByAccountNumber(String accountNumber);
    void deleteByCustomerId(Long customerId);
}
