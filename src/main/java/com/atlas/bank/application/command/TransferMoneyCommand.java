package com.atlas.bank.application.command;

import java.math.BigDecimal;

import lombok.Builder;

@Builder
public record TransferMoneyCommand(
        Long fromId,
        Long toId,
        BigDecimal amount
) {}
