package com.example.accounts.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "accounts")
@Getter @Setter @ToString
public class AccountsContactInfoDto {

    private Map<String, String> contactDetails;
    private String message;
    private List<String> onCallSupport;
}
