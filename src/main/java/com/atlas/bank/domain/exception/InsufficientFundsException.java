package com.atlas.bank.domain.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

  public InsufficientFundsException(Long accountId, BigDecimal balance, BigDecimal amount) {

    super(
        String.format(
            "La cuenta %d tiene un saldo de %s y se intentó transferir %s",
            accountId, balance, amount));
  }
}
