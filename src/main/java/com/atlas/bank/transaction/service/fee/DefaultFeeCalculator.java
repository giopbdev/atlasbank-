package com.atlas.bank.transaction.service.fee;

import com.atlas.bank.account.model.AccountType;
import java.math.BigDecimal;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class DefaultFeeCalculator implements FeeCalculator {

  @Override
  public boolean supports(AccountType accountType) {

    return true;
  }

  @Override
  public BigDecimal calculate(BigDecimal amount) {

    return BigDecimal.ZERO;
  }
}
