package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @PostMapping("path")
    public Account createAccount(@Valid @RequestBody Account account) {
        return accountRepository.save(account);
    }
    
    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id) {
        accountRepository.deleteById(id);
    }

    @GetMapping("/net-worth")
    public java.math.BigDecimal calculateNetWorth() {
        List<Account> accounts = accountRepository.findAll();
        java.math.BigDecimal netWorth = java.math.BigDecimal.ZERO;

        for (Account account : accounts) {
            netWorth = netWorth.add(account.getBalance());
        }

        return netWorth;
    }
}