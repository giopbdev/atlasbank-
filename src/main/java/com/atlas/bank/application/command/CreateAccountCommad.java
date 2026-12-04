package com.atlas.bank.application.command;

import java.math.BigDecimal;

import com.atlas.bank.domain.model.account.AccountType;

import lombok.Builder;

@Builder
public record CreateAccountCommad(
   String accountNumber,
   String ownerName,
   String email,
   AccountType type,
   BigDecimal balance
) {}
