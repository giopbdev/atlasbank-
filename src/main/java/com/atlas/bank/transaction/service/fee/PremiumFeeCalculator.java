package com.atlas.bank.transaction.service.fee;

import com.atlas.bank.account.model.AccountType;
import java.math.BigDecimal;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class PremiumFeeCalculator implements FeeCalculator {

  @Override
  public boolean supports(AccountType accountType) {

    return accountType == AccountType.PREMIUM;
  }

  @Override
  public BigDecimal calculate(BigDecimal amount) {

    return BigDecimal.ZERO;
  }
}
