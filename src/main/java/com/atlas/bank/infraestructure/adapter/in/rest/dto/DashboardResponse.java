package com.atlas.bank.infraestructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponse {

  private Long accoundId;
  private String accountNumber;
  private String ownerName;
  private String type;
  private BigDecimal balance;
  private String status;
  private List<TransactionResponse> recentTransactions;
}
