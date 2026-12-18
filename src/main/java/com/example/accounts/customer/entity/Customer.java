package com.example.accounts.customer.entity;

import com.example.accounts.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "customers")
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends BaseEntity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @NotBlank(message = "name cannot be blank")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(message = "email cannot be blank")
    @Column(name = "email", nullable = false,unique = true)
    private String email;

    @NotBlank(message = "mobileNumber cannot be blank ")
    @Column(name = "mobile_number", nullable = false,unique = true)
    private String mobileNumber;

}
