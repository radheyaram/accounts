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

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@RefreshScope
public class CustomerController {

    private final ICustomerService customerService;

    @Value("${build.version}")
    private String imageVersion;
    private final Environment environment;
    private final AccountsContactInfoDto accountsContactInfoDto;

    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseCustomerDto> createCustomer(@Valid @RequestBody RequestCustomerDto requestCustomerDto) {
        ResponseCustomerDto savedCustomerDto = customerService.createCustomer(requestCustomerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomerDto);
    }

    @GetMapping(value = "/buildVersion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.status(HttpStatus.OK).body(imageVersion);
    }

    @GetMapping(value = "/message", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getMsg() {
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("HELLO_WORLD"));
    }

    @GetMapping("/contact-info")
    public ResponseEntity<AccountsContactInfoDto> fetchContactInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(accountsContactInfoDto);
    }
}
