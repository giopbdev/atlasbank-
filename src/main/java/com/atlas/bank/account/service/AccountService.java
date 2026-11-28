package com.atlas.bank.account.service;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.account.model.Account;
import com.atlas.bank.account.repository.DomainAccountRepository;
import com.atlas.bank.shared.annotations.LogExecution;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@LogExecution
@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {

  private final DomainAccountRepository accountRepository;

  @Override
  @Transactional
  public Account create(Account account) {
    return this.accountRepository.save(account);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Account> findAll() {
    return this.accountRepository.findAll();
  }

  @Override
  @Transactional(readOnly = true)
  public Account findById(Long id) {
    return accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
  }
}
