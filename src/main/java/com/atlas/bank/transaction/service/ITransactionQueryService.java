package com.atlas.bank.transaction.service;

import java.util.List;

import com.atlas.bank.transaction.model.Transaction;

public interface ITransactionQueryService {

    List<Transaction> getByAccountId(Long accountId);
}
