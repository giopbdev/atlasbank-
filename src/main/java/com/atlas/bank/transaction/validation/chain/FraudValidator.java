package com.atlas.bank.transaction.validation.chain;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.atlas.bank.transaction.service.exception.FraudCheckException;
import com.atlas.bank.transaction.service.fraud.FraudChecker;
import com.atlas.bank.transaction.service.transfer.TransferContext;

import lombok.RequiredArgsConstructor;

@Component
@Order(3)
@RequiredArgsConstructor
public class FraudValidator implements TransferValidator {


    private final FraudChecker fraudChecker;

    @Override
    public void validate(TransferContext ctx) {

        var fraudCheckResult = fraudChecker.check(ctx.from().getId(),
                ctx.amount());
        if (fraudCheckResult.blocked()) {
            throw new FraudCheckException(fraudCheckResult.reason());
        }

    }

}
