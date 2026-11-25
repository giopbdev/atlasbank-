package com.atlas.bank.account.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.atlas.bank.account.dto.DashboardResponse;
import com.atlas.bank.transaction.dto.TransactionMapper;
import com.atlas.bank.transaction.dto.TransactionResponse;
import com.atlas.bank.transaction.service.ITransactionQueryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountDashboardFacade {

     private final IAccountService accountService;
     private final ITransactionQueryService transactionQueryService;
     private final TransactionMapper transactionMapper;

     public DashboardResponse getDashboard(Long accountId){

        var account = accountService.findById(accountId);
        List<TransactionResponse> transactions = transactionQueryService
             .getByAccountId(accountId)
             .stream()
             .map(transactionMapper::toResponse)
             .toList();



         return DashboardResponse.builder()
                     .accoundId(account.getId())
                     .accountNumber(account.getAccountNumber())
                     .ownerName(account.getOwnerName())
                     .type(account.getType().name())
                     .balance(account.getBalance())
                     .status(account.getStatus().name())
                     .recentTransactions(transactions)
                     .build();

     }

}
