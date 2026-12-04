package com.atlas.bank.application.port.in;

import com.atlas.bank.application.command.CreateAccountCommad;
import com.atlas.bank.domain.model.account.Account;

public interface CreateAccountUseCase {

  Account create(CreateAccountCommad commad);
}
