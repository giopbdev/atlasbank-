package com.atlas.bank.transaction.validation.chain;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.atlas.bank.transaction.exception.InsufficientFoundsException;
import com.atlas.bank.transaction.service.transfer.TransferContext;

@Component
@Order(2)
public class SufficientFundsValidator implements TransferValidator {

    @Override
    public void validate(TransferContext ctx) {

        if (ctx.from().getBalance().compareTo(ctx.amount()) < 0) {
            throw new InsufficientFoundsException(
                    ctx.from().getId(), ctx.from().getBalance(), ctx.amount());
        }

    }

}
