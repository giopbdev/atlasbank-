package com.atlas.bank.application.service;

import com.atlas.bank.application.command.CreateAccountCommad;
import com.atlas.bank.application.port.in.CreateAccountUseCase;
import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.ListAccountUseCase;
import com.atlas.bank.application.port.out.AccountRepositoryPort;
import com.atlas.bank.domain.exception.AccountNotFoundException;
import com.atlas.bank.domain.model.account.Account;
import com.atlas.bank.domain.model.shared.Currency;
import com.atlas.bank.domain.model.shared.Email;
import com.atlas.bank.domain.model.shared.Money;
import com.atlas.bank.domain.model.shared.annotations.LogExecution;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@LogExecution
@Service
@RequiredArgsConstructor
public class AccountService implements CreateAccountUseCase, ListAccountUseCase, GetAccountUseCase {

    private final AccountRepositoryPort accountRepository;

    @Override
    @Transactional
    public Account create(CreateAccountCommad commad) {

        var account = Account.builder()
                .accountNumber(commad.accountNumber())
                .ownerName(commad.ownerName())
                .email(Email.of(commad.email()))
                .type(commad.type())
                .balance(Money.of(commad.balance(), Currency.COP))
                .build();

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
