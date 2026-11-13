package com.atlas.bank.transaction.service.fee;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class DefaultFeeCalculator implements FeeCalculator{

    @Override
    public boolean supports(String accountType) {
        
        return true; 
    }

    @Override
    public BigDecimal calculate(BigDecimal amount) {
        
        return BigDecimal.ZERO; 
    }

}
