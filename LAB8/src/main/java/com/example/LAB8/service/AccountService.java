package com.example.LAB8.service;

import com.example.LAB8.model.Account;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    List<Account> accounts = new ArrayList<>();

    public AccountService() {
        // Tạo sẵn 2 tài khoản để test
        accounts.add(new Account("user", "123", "Nguyen Van User", "user@gmail.com", false));
        accounts.add(new Account("admin", "123", "Tran Van Admin", "admin@gmail.com", true));
    }

    public Account findById(String username) {
        return accounts.stream()
                .filter(acc -> acc.getUsername().equals(username))
                .findFirst().orElse(null);
    }
}