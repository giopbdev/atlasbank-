package com.atlas.bank.account.service;

import com.atlas.bank.account.model.Account;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Slf4j
@Component
// @Primary
public class AuditableAccountService implements IAccountService {

  private final IAccountService delegate;

  public AuditableAccountService(@Qualifier("accountService") IAccountService delegate) {
    this.delegate = delegate;
  }

  @Override
  public Account create(Account account) {

    log.info(
        "Creando cuenta - numero {}, titular {}",
        account.getAccountNumber(),
        account.getOwnerName());
    var created = delegate.create(account);
    log.info("Creada cuenta exitosamente - ID: {}", created.getId());

    return created;
  }

  @Override
  public List<Account> findAll() {
    log.info("Se estan llamado todos los datos!");
    return delegate.findAll();
  }

  @Override
  public Account findById(Long id) {
    log.info("Se esta consultado una cuenta con el Id: {}", id);
    return delegate.findById(id);
  }
}
