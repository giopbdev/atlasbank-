package com.atlas.bank.application.query;

import java.math.BigDecimal;
import java.util.List;

import lombok.Builder;

@Builder
public record DashboardReadModel(
    Long accountId,
    String accountNumber,
    String ownerName,
    String type,
    BigDecimal balance,
    String status,
    List<TransactionReadModel> recentTransactions
) {
}
