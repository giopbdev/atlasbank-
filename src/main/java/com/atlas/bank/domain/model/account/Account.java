package com.atlas.bank.domain.model.account;

import com.atlas.bank.domain.exception.InsufficientFundsException;
import com.atlas.bank.domain.model.shared.Currency;
import com.atlas.bank.domain.model.shared.Email;
import com.atlas.bank.domain.model.shared.MoneyD;
import java.time.LocalDateTime;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class Account {

  @EqualsAndHashCode.Include private Long id;
  private String accountNumber;
  private String ownerName;
  private Email email;
  private AccountType type;
  private MoneyD balance;
  private AccountStatus status;
  private LocalDateTime createdAt;
  private Long customerId;

  public void deposit(MoneyD amount) {
    if (amount.isNegative()) {
      throw new IllegalArgumentException("El monto a depositar no puede ser negativo");
    }
    balance = balance.add(amount);
  }

  public void withdraw(MoneyD amount) {
    if (amount.isNegative()) {
      throw new IllegalArgumentException("El monto a retirar no puede ser negativo");
    }
    if (balance.isLessThan(amount)) {
      throw new InsufficientFundsException(id, balance.getAmount(), amount.getAmount());
    }
    balance = balance.subtract(amount);
  }

  public void initDefaults() {
    if (status == null) status = AccountStatus.ACTIVE;
    if (balance == null) balance = MoneyD.zero(Currency.ARS);
    if (createdAt == null) createdAt = LocalDateTime.now();
  }
}
