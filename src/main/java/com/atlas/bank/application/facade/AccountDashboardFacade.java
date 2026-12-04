package com.atlas.bank.application.facade;

import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.GetTransactionByAccountUseCase;
import com.atlas.bank.application.query.DashboardReadModel;
import com.atlas.bank.application.query.GetAccountStatementQuery;
import com.atlas.bank.application.query.TransactionReadModel;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountDashboardFacade {

  private final GetAccountUseCase getAccountUseCase;
  private final GetTransactionByAccountUseCase getTransactionAccountByUseCase;


  public DashboardReadModel getDashboard(Long accountId) {

    var account = getAccountUseCase.findById(accountId);
    List<TransactionReadModel> transactions =
        getTransactionAccountByUseCase.getByAccountId(GetAccountStatementQuery.builder()
                                                            .accountId(accountId).build());

    return DashboardReadModel.builder()
        .accountId(account.getId())
        .accountNumber(account.getAccountNumber())
        .ownerName(account.getOwnerName())
        .type(account.getType().name())
        .balance(account.getBalance().getAmount())
        .status(account.getStatus().name())
        .recentTransactions(transactions)
        .build();
  }
}
