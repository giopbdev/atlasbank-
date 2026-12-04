package com.atlas.bank.application.query;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;

@Builder
public record TransactionReadModel(
     Long transactionId,
     String type,
     Long sourceAccountId,
     Long targetAccoundId,
     BigDecimal amount,
     BigDecimal fee,
     String state,
     LocalDateTime createAt
) {

}
