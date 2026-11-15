package com.atlas.bank.transaction.exception;

import java.math.BigDecimal;

public class InsufficientFoundsException extends RuntimeException {

    public InsufficientFoundsException(
            Long accountId,
            BigDecimal balance,
            BigDecimal amount) {

        super(String.format(
                "La cuenta %d tiene un saldo de %s y se intentó transferir %s",
                accountId, balance, amount));
    }

}
