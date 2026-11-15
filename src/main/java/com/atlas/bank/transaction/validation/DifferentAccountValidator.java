package com.atlas.bank.transaction.validation;

import com.atlas.bank.transaction.dto.TransferRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DifferentAccountValidator implements ConstraintValidator<DifferentAccounts, TransferRequest> {

    @Override
    public boolean isValid(TransferRequest transferRequest,
                ConstraintValidatorContext context) {
        
        if (transferRequest.getFromAccountId() == null || transferRequest.getToAccountId() == null) {
            return true; 
        }
        return !transferRequest.getFromAccountId()
               .equals(transferRequest.getToAccountId()); 
    }

}
