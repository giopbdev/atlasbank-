package com.atlas.bank.transaction.model.state;

import com.atlas.bank.transaction.model.TransactionStatus;

public sealed interface TransactionState permits PendingState, ValidatedState,
 ExecutedState, RejectedState, ReversedState {

    TransactionStatus status();

    default TransactionState validate(){
         throw new IllegalStateException(
            "No se puede ejecutar una trnsaccion en estado "+ status());
    }

    default TransactionState execute(){
         throw new IllegalStateException(
            "No se puede ejecutar una trnsaccion en estado "+ status());
    }

    default TransactionState reject(String reason){
         throw new IllegalStateException(
            "No se puede ejecutar una trnsaccion en estado "+ status() +"por: "+ reason);
    }

    default TransactionState reverse(){
         throw new IllegalStateException(
            "No se puede ejecutar una trnsaccion en estado "+ status());
    }
}
