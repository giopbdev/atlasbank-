package com.atlas.bank.application.service;

import com.atlas.bank.application.command.CreateAccountCommad;
import com.atlas.bank.application.port.in.CreateAccountUseCase;
import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.ListAccountUseCase;
import com.atlas.bank.domain.model.account.Account;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Slf4j
@Component
// @Primary
public class AuditableAccountService
    implements CreateAccountUseCase, ListAccountUseCase, GetAccountUseCase {

  private final CreateAccountUseCase createAccountUseCase;
  private final ListAccountUseCase listAccountUseCase;
  private final GetAccountUseCase getAccountUseCase;

  public AuditableAccountService(
      @Qualifier("accountService") CreateAccountUseCase createAccountUseCase,
      @Qualifier("accountService") ListAccountUseCase listAccountUseCase,
      @Qualifier("accountService") GetAccountUseCase getAccountUseCase) {
    this.createAccountUseCase = createAccountUseCase;
    this.listAccountUseCase = listAccountUseCase;
    this.getAccountUseCase = getAccountUseCase;
  }

  @Override
  public Account create(CreateAccountCommad command) {

    log.info(
        "Creando cuenta - numero {}, titular {}",
        command.accountNumber(),
        command.ownerName());
    var created = createAccountUseCase.create(command);
    log.info("Creada cuenta exitosamente - ID: {}", created.getId());

    return created;
  }

  @Override
  public List<Account> findAll() {
    log.info("Se estan llamado todos los datos!");
    return listAccountUseCase.findAll();
  }

  @Override
  public Account findById(Long id) {
    log.info("Se esta consultado una cuenta con el Id: {}", id);
    return getAccountUseCase.findById(id);
  }
}
