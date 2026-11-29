package com.atlas.bank.infraestructure.adapter.in.rest;

import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.GetTransactionByAccountUseCase;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.DashboardResponse;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.TransactionMapper;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.TransactionResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountDashboardFacade {

  private final GetAccountUseCase getAccountUseCase;
  private final GetTransactionByAccountUseCase getTransactionAccountByUseCase;
  private final TransactionMapper transactionMapper;

  public DashboardResponse getDashboard(Long accountId) {

    var account = getAccountUseCase.findById(accountId);
    List<TransactionResponse> transactions =
        getTransactionAccountByUseCase.getByAccountId(accountId).stream()
            .map(transactionMapper::toResponse)
            .toList();

    return DashboardResponse.builder()
        .accoundId(account.getId())
        .accountNumber(account.getAccountNumber())
        .ownerName(account.getOwnerName())
        .type(account.getType().name())
        .balance(account.getBalance().getAmount())
        .status(account.getStatus().name())
        .recentTransactions(transactions)
        .build();
  }
}
