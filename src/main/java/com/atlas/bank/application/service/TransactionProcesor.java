package com.atlas.bank.application.service;

import com.atlas.bank.application.port.out.TransactionRepositoryPort;
import com.atlas.bank.domain.model.transaction.Transaction;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class TransactionProcesor<C> {

  protected final TransactionRepositoryPort transactionRepository;

  // No se puede utilizar el final por que no aplicaria el @Transactional
  @Transactional
  public Transaction process(C context) {
    validate(context);
    var fee = calculateFee(context);
    execute(context, fee);
    return save(context, fee);
  }

  protected abstract void validate(C context);

  protected abstract BigDecimal calculateFee(C context);

  protected abstract void execute(C context, BigDecimal fee);

  protected abstract Transaction save(C context, BigDecimal fee);
}
