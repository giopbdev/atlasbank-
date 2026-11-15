package com.atlas.bank.account.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.account.model.Account;
import com.atlas.bank.account.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class AccountService implements IAccountService {

    private final AccountRepository accountRepository;
  
    @Override
    public Account create(Account account) {
        return this.accountRepository.save(account);
    }

    @Override
    public List<Account> findAll() {
        return this.accountRepository.findAll();
    }
    
    @Override
    public Account findById(Long id) {
        return accountRepository.findById(id).orElseThrow(
                () -> new AccountNotFoundException(id));
    }
    

    

    
}
