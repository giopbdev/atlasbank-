package com.atlas.bank.infraestructure.adapter.out.persistence;

import com.atlas.bank.application.port.out.AccountRepositoryPort;
import com.atlas.bank.domain.model.account.Account;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaAccountRepositoryAdapter implements AccountRepositoryPort {

  private final SpringDataAccountRepository accountRepository;
  private final AccountPersistenceMapper mapper;

  @Override
  public Optional<Account> findById(Long id) {

    return accountRepository.findById(id).map(mapper::toDomain);
  }

  @Override
  public List<Account> findAll() {

    return accountRepository.findAll().stream().map(mapper::toDomain).toList();
  }

  @Override
  public Account save(Account account) {

    account.initDefaults();
    AccountJpaEntity entity = mapper.toJpaEntity(account);
    AccountJpaEntity saved = accountRepository.save(entity);

    return mapper.toDomain(saved);
  }
}
