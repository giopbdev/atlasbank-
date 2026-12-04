package com.atlas.bank.application.query;

import lombok.Builder;

@Builder
public record GetAccountStatementQuery(Long accountId) {

}
