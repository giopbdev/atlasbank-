package com.atlas.bank.application.service;

import com.atlas.bank.domain.model.transaction.Transaction;
import com.atlas.bank.domain.model.transaction.TransactionStatus;
import com.atlas.bank.domain.model.transaction.TransactionType;
import com.atlas.bank.domain.model.transaction.TransferContext;
import com.atlas.bank.domain.model.transaction.state.PendingState;
import java.math.BigDecimal;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionFactory {

  public Transaction createTransfer(TransferContext context, BigDecimal fee) {

    // crear transaccion
    Transaction transaction =
        Transaction.builder()
            .type(TransactionType.TRANSFER)
            .sourceAccountId(context.from().getId())
            .targetAccountId(context.to().getId())
            .amount(context.amount())
            .fee(fee)
            .status(TransactionStatus.PENDING)
            .build();

    transaction.advanceTo(new PendingState());

    return transaction;
  }
}
