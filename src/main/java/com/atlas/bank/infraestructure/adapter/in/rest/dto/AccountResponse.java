package com.atlas.bank.infraestructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class AccountResponse {

  private Long id;
  private String accountNumber;
  private String ownerName;
  private String email;
  private String type; // SAVING, CHEKING
  private BigDecimal balance;
  private String status; // ACTIVE CLOSED,
  private LocalDateTime createdAt;
}
