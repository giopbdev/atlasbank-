package com.atlas.bank.domain.service;

import com.atlas.bank.domain.model.account.Account;
import com.atlas.bank.domain.model.shared.MoneyD;
import java.math.BigDecimal;

public class TransferDomainService {

  public void transfer(Account from, Account to, BigDecimal amount, BigDecimal fee) {

    MoneyD totalDebit = MoneyD.of(amount.add(fee), from.getBalance().getCurrency());
    MoneyD depositAmount = MoneyD.of(amount, to.getBalance().getCurrency());

    from.withdraw(totalDebit);
    to.deposit(depositAmount);
  }
}
