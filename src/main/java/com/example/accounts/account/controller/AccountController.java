package com.example.accounts.account.controller;

import com.example.accounts.account.dto.RequestAccountDto;
import com.example.accounts.account.dto.ResponseAccountDto;
import com.example.accounts.account.service.IAccountService;
import com.example.accounts.common.dto.ResponseDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
public class AccountController {

    private final IAccountService accountService;

    @PostMapping("/customers/{customerId}")
    public ResponseEntity<ResponseDto> createAccount(@Valid @PathVariable @Min(value = 1, message = "Customer ID must be greater than zero") Long customerId) {
        boolean isCreated = accountService.createAccount(customerId);
        if (!isCreated) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDto("500", "Account creation failed"));
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "Account created successfully"));
    }

    @GetMapping("/fetch")
    public ResponseEntity<ResponseAccountDto> fetchAccountDetails(@Valid @RequestParam
                                                                  @NotBlank(message = "Mobile number is required")
                                                                  @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must contain 10 digits")
                                                                  String mobileNumber) {
        ResponseAccountDto dto = accountService.fetchAccountDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody RequestAccountDto requestAccountDto) {
        boolean isUpdated = accountService.updateAccountDetails(requestAccountDto);
        if (!isUpdated) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseDto("417", "Unable to process the account update request"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto("200", "Account updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteAccount(@Valid @RequestParam
                                           @NotBlank(message = "Mobile number is required")
                                           @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must contain 10 digits")
                                           String mobileNumber) {
        boolean isUpdated = accountService.deleteAccount(mobileNumber);
        if (!isUpdated) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseDto("417", "Unable to process the account delete request"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto("200", "Account deleted successfully"));
    }
}
