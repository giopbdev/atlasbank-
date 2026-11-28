package com.atlas.bank.account.model;

import com.atlas.bank.shared.model.Currency;
import com.atlas.bank.shared.model.Email;
import com.atlas.bank.shared.model.Money;
import com.atlas.bank.transaction.exception.InsufficientFoundsException;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tbl_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Account {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @EqualsAndHashCode.Include
  private Long id;

  @Column(name = "account_number", nullable = false, unique = true)
  private String accountNumber;

  @Column(name = "owner_name", nullable = false)
  private String ownerName;

  @Embedded
  @AttributeOverride(name = "value", column = @Column(name = "account_email", nullable = false))
  private Email email;

  @Column(name = "account_type", length = 20)
  private AccountType type; // SAVING, CHEKING

  @Embedded
  @AttributeOverrides({
    @AttributeOverride(name = "amount", column = @Column(name = "balance", nullable = false)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "currency", nullable = false, length = 3))
  })
  private Money balance;

  @Enumerated(EnumType.STRING)
  @Column(name = "account_status", nullable = false)
  private AccountStatus status; // ACTIVE CLOSED,

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "customer_id")
  private Long customerId;

  @PrePersist
  public void prePersist() {
    this.createdAt = LocalDateTime.now();
    if (status == null) {
      status = AccountStatus.ACTIVE;
    }
    if (balance == null) {
      balance = Money.zero(Currency.COP);
    }
  }

  public void deposit(Money amount) {

    if (amount.isNegative()) {
      throw new IllegalArgumentException("El monto no puede ser negativo!");
    }

    balance = balance.add(amount);
  }

  public void withDraw(Money amount) {

    if (amount.isNegative()) {
      throw new IllegalArgumentException("El monto a retirar no puede ser negativo!");
    }

    if (balance.isLessThan(amount)) {
      throw new InsufficientFoundsException(id, balance.getAmount(), amount.getAmount());
    }

    balance = balance.subtract(amount);
  }
}
