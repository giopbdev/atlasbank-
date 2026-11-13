package com.atlas.bank.transaction.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionQueryService implements ITransactionQueryService {

    private final TransactionRepository transactionRepository;
     
     @Override
     public List<Transaction> getByAccountId(Long accountId) {
        
        return transactionRepository.findBySourceAccountIdOrTargetAccountId(accountId, accountId); 
    }
}
