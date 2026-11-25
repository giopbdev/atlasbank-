package com.atlas.bank.transaction.validation.chain;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.atlas.bank.account.model.AccountStatus;
import com.atlas.bank.transaction.exception.AccountNotActiveException;
import com.atlas.bank.transaction.service.transfer.TransferContext;

@Component
@Order(1)
public class AccountStatusValidator implements TransferValidator {

    @Override
    public void validate(TransferContext ctx) {

        if (ctx.from().getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(
                    ctx.from().getId(), ctx.from().getStatus().name());
        }

        if (ctx.to().getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(ctx.to().getId(), ctx.to().getStatus().name());
        }

    }

}
