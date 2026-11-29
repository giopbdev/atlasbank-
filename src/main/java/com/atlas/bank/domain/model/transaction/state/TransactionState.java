package com.atlas.bank.domain.model.transaction.state;

import com.atlas.bank.domain.model.transaction.TransactionStatus;

public sealed interface TransactionState
    permits PendingState, ValidatedState, ExecutedState, RejectedState, ReversedState {

  TransactionStatus status();

  default TransactionState validate() {
    throw new IllegalStateException("No se puede ejecutar una trnsaccion en estado " + status());
  }

  default TransactionState execute() {
    throw new IllegalStateException("No se puede ejecutar una trnsaccion en estado " + status());
  }

  default TransactionState reject(String reason) {
    throw new IllegalStateException(
        "No se puede ejecutar una trnsaccion en estado " + status() + "por: " + reason);
  }

  default TransactionState reverse() {
    throw new IllegalStateException("No se puede ejecutar una trnsaccion en estado " + status());
  }
}
