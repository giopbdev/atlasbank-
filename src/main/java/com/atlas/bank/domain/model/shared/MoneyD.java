package com.atlas.bank.domain.model.shared;

import java.math.BigDecimal;
import java.math.RoundingMode;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class MoneyD {

  private BigDecimal amount;
  private Currency currency;

  private MoneyD(BigDecimal amount, Currency currency) {
    if (amount == null) {
      throw new IllegalArgumentException("El monto no puede ser nulo");
    }
    this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    this.currency = currency;
  }

  public static MoneyD of(BigDecimal amount, Currency currency) {
    return new MoneyD(amount, currency);
  }

  public static MoneyD zero(Currency currency) {
    return new MoneyD(BigDecimal.ZERO, currency);
  }

  public MoneyD add(MoneyD other) {
    validateSameCurrency(other);
    return MoneyD.of(this.amount.add(other.amount), this.currency);
  }

  public MoneyD subtract(MoneyD other) {
    validateSameCurrency(other);
    return MoneyD.of(this.amount.subtract(other.amount), this.currency);
  }

  public boolean isGreaterThan(MoneyD other) {
    validateSameCurrency(other);
    return this.amount.compareTo(other.amount) > 0;
  }

  public boolean isLessThan(MoneyD other) {
    validateSameCurrency(other);
    return this.amount.compareTo(other.amount) < 0;
  }

  public boolean isNegative() {
    return this.amount.compareTo(BigDecimal.ZERO) < 0;
  }

  private void validateSameCurrency(MoneyD other) {
    if (currency != other.currency) {
      throw new IllegalArgumentException(
          "No se pueden operar montos en monedas distintas: "
              + this.currency
              + " vs "
              + other.currency);
    }
  }

  @Override
  public String toString() {
    return amount.toPlainString() + " " + currency;
  }
}
