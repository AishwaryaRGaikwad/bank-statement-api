package com.bank.bank_statement_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankStatementApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankStatementApiApplication.class, args);
        System.out.println("✅ Bank Statement API running on port 8081");
    }
}
