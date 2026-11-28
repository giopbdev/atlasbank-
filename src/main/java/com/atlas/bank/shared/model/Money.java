package com.atlas.bank.shared.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.math.BigDecimal;
import java.math.RoundingMode;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable // No tiene tabla propia es una columna de quien lo contenga
@Getter // Es inmutable
@NoArgsConstructor
@EqualsAndHashCode // Compara todos los campos
public class Money {

  @Column(nullable = false)
  private BigDecimal amount;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 3)
  private Currency currency;

  private Money(BigDecimal amount, Currency currency) {

    if (amount == null) {
      throw new IllegalArgumentException("El monto no puede ser nulo");
    }

    this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    this.currency = currency;
  }

  public static Money of(BigDecimal amount, Currency currency) {
    return new Money(amount, currency);
  }

  public static Money zero(Currency currency) {
    return new Money(BigDecimal.ZERO, currency);
  }

  public Money add(Money other) {
    validateSameCurrency(other);
    return Money.of(this.amount.add(other.amount), this.currency);
  }

  public Money subtract(Money other) {
    validateSameCurrency(other);
    return Money.of(this.amount.subtract(other.amount), this.currency);
  }

  public boolean isGreaterThan(Money other) {
    validateSameCurrency(other);
    return this.amount.compareTo(other.amount) > 0;
  }

  public boolean isLessThan(Money other) {
    validateSameCurrency(other);
    return this.amount.compareTo(other.amount) < 0;
  }

  public boolean isNegative() {
    return amount.compareTo(BigDecimal.ZERO) < 0;
  }

  private void validateSameCurrency(Money other) {
    if (other == null) {
      throw new IllegalArgumentException("El monto no puede ser nulo");
    }

    if (this.currency != other.currency) {
      throw new IllegalArgumentException(
          "No se puede operar con monedas distintas: %s vs %s"
              .formatted(this.currency, other.currency));
    }
  }

  @Override
  public String toString() {
    return amount.toPlainString() + " " + currency;
  }
}
