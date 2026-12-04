package com.atlas.bank.application.service;

import com.atlas.bank.application.command.CreateAccountCommad;
import com.atlas.bank.application.port.in.CreateAccountUseCase;
import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.ListAccountUseCase;
import com.atlas.bank.domain.model.account.Account;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@Primary
public class CachedAccountService
    implements CreateAccountUseCase, ListAccountUseCase, GetAccountUseCase {

  private final CreateAccountUseCase createAccountUseCase;
  private final ListAccountUseCase listAccountUseCase;
  private final GetAccountUseCase getAccountUseCase;
  private final Map<Long, Account> cache = new ConcurrentHashMap<>();

  public CachedAccountService(
      @Qualifier("auditableAccountService") CreateAccountUseCase createAccountUseCase,
      @Qualifier("auditableAccountService") ListAccountUseCase listAccountUseCase,
      @Qualifier("auditableAccountService") GetAccountUseCase getAccountUseCase) {
    this.createAccountUseCase = createAccountUseCase;
    this.listAccountUseCase = listAccountUseCase;
    this.getAccountUseCase = getAccountUseCase;
  }

  @Override
  public Account create(CreateAccountCommad command) {

    Account created = createAccountUseCase.create(command);
    cache.put(created.getId(), created);
    log.info("Cuenta {} agregada al cache", created.getId());
    return created;
  }

  @Override
  public List<Account> findAll() {

    return listAccountUseCase.findAll();
  }

  @Override
  public Account findById(Long id) {

    Account cached = cache.get(id);

    if (cached != null) {
      log.info("Cuenta {} encontrada en cache -No se llama al servicio real! ", id);
      return cached;
    }
    log.info("Cuanta {} no esta en cache  - delegando al servicio real! ", id);
    Account account = getAccountUseCase.findById(id);
    cache.put(id, account);
    return account;
  }
}
