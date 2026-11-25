package com.atlas.bank.transaction.service.fee;

import com.atlas.bank.account.model.AccountType;
import java.math.BigDecimal;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class SavingFeeCalculator implements FeeCalculator {

  @Override
  public boolean supports(AccountType accountType) {

    return accountType == AccountType.SAVINGS;
  }

  @Override
  public BigDecimal calculate(BigDecimal amount) {

    return amount.multiply(new BigDecimal("0.015"));
  }
}
