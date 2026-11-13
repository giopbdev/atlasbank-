package com.atlas.bank.transaction.service;

import java.math.BigDecimal;

import com.atlas.bank.transaction.model.Transaction;

@FunctionalInterface
public interface ITransferService {

    Transaction execute(Long fromId, Long toId, BigDecimal amount); 
}
