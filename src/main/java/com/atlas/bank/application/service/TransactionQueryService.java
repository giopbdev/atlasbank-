package com.atlas.bank.application.service;

import com.atlas.bank.application.port.in.GetTransactionByAccountUseCase;
import com.atlas.bank.application.port.out.TransactionRepositoryPort;
import com.atlas.bank.application.query.GetAccountStatementQuery;
import com.atlas.bank.application.query.TransactionReadModel;
import com.atlas.bank.domain.model.transaction.Transaction;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionQueryService implements GetTransactionByAccountUseCase {

    private final TransactionRepositoryPort transactionRepository;

    @Override
    public List<TransactionReadModel> getByAccountId(GetAccountStatementQuery query) {

        return transactionRepository.findBySourceAccountIdOrTargetAccountId(
                query.accountId(), query.accountId())
                .stream()
                .map(this::toReadModel)
                .toList();
    }

    private TransactionReadModel toReadModel(Transaction transaction) {

        return TransactionReadModel.builder()
                .transactionId(transaction.getId())
                .type(transaction.getType().name())
                .sourceAccountId(transaction.getSourceAccountId())
                .targetAccoundId(transaction.getTargetAccountId())
                .amount(transaction.getAmount())
                .fee(transaction.getFee())
                .state(transaction.getStatus().name())
                .createAt(transaction.getCreatedAt())
                .build();
    }
}
