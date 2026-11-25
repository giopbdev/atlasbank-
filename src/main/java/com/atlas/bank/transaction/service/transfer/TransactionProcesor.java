package com.atlas.bank.transaction.service.transfer;

import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.repository.TransactionRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class TransactionProcesor<C> {

  protected final TransactionRepository transactionRepository;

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
