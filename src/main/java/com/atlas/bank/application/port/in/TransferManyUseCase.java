package com.atlas.bank.application.port.in;

import com.atlas.bank.domain.model.transaction.Transaction;
import java.math.BigDecimal;

public interface TransferManyUseCase {

  Transaction tranfer(Long fromId, Long toId, BigDecimal amount);
}
