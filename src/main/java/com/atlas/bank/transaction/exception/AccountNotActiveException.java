package com.atlas.bank.transaction.exception;

public class AccountNotActiveException extends RuntimeException {

    public AccountNotActiveException(
            Long accountId,
            String status) {

        super(String.format(
                "La cuenta %d no está activa. Estado actual: %s",
                accountId, status));

    }
}
