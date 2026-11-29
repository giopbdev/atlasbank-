package com.atlas.bank.infraestructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.Data;

@Data
@DifferentAccounts
public class TransferRequest {

  @NotNull(message = "La cuenta de origen es obligatoria!")
  private Long fromAccountId;

  @NotNull(message = "La cuenta destino es obligatoria!")
  private Long toAccountId;

  @NotNull(message = "El monto es obligatorio!")
  @Positive(message = "El monto debe ser mayor a cero")
  private BigDecimal amount;
}
