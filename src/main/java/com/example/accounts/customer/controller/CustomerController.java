package com.example.accounts.customer.controller;

import com.example.accounts.common.dto.AccountsContactInfoDto;
import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.dto.ResponseCustomerDto;
import com.example.accounts.customer.service.ICustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@RefreshScope
public class CustomerController {

    private final ICustomerService customerService;
    private final Environment environment;
    @Value("${build.version}")
    private  String imageVersion ;
    private final AccountsContactInfoDto accountsContactInfoDto;
    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseCustomerDto> createCustomer(@Valid @RequestBody RequestCustomerDto requestCustomerDto) {
        ResponseCustomerDto savedCustomerDto = customerService.createCustomer(requestCustomerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomerDto);
    }

    @GetMapping("/greeting")
    public ResponseEntity<Map<String,String>> getGreeting() {
        return ResponseEntity.ok(Map.of("greeting", environment.getProperty("HELLO_WORLD", "Hello World!")));
    }

    @GetMapping("/build-info")
    public ResponseEntity<String> getImageVersion() {
        return ResponseEntity.ok(imageVersion);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<AccountsContactInfoDto> getAccountsContactInfo() {
        return ResponseEntity.ok(accountsContactInfoDto);
    }
}
