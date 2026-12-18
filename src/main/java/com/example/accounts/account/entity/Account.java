package com.example.accounts.account.entity;

import com.example.accounts.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Account extends BaseEntity {
    @Id
    @Column(name = "account_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId ;

    @Column(name = "account_number",unique = true,nullable = false,length = 10)
    @Pattern(regexp = "^[0-9]{10}$", message = "Invalid account number")
    private String accountNumber;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "account_type",nullable = false)
    @Pattern(regexp = "SAVING|CURRENT",
            message = "accountType must be SAVING or CURRENT")
    private String accountType;

    @Column(name = "branch_address",nullable = false)
    private String branchAddress;
}
