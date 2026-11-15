package com.atlas.bank.transaction.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.account.model.Account;
import com.atlas.bank.account.repository.AccountRepository;
import com.atlas.bank.transaction.exception.AccountNotActiveException;
import com.atlas.bank.transaction.exception.InsufficientFoundsException;
import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.repository.TransactionRepository;
import com.atlas.bank.transaction.service.fee.FeeCalculator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransferService implements ITransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    //Patron Strategy
    private final List<FeeCalculator> feeCalculators;
    

    @Override
    @Transactional 
    public Transaction execute(Long fromId, Long toId, BigDecimal amount) {

        //Buscar cuentes; 
        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new AccountNotFoundException(fromId));
        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new AccountNotFoundException(toId));

        //Validar que la cuenta este activa 
        if (!"ACTIVE".equals(from.getStatus())) {
            throw new AccountNotActiveException(fromId, from.getStatus());
        }
        if (!"ACTIVE".equals(to.getStatus())) {
            throw new AccountNotActiveException(toId, to.getStatus());
        }
        //Validar los fondos 
        if (from.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFoundsException(fromId, from.getBalance(), amount);
        }
        //Calcular comisiones 
        BigDecimal fee = feeCalculators.stream()
                .filter(fc -> fc.supports(from.getType()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No hay calculador para el tipo " + from.getType()))
                .calculate(amount);
                 
        // if ("SAVINGS".equals(from.getType())) {
            // fee = amount.multiply(new BigDecimal("0.01"));
        // } else if ("CHECKING".equals(from.getType())) {
            // fee = amount.multiply(new BigDecimal("0.015"));
        // } else {
            // fee = BigDecimal.ZERO;
        // }

        //Actualizacion de saldos 
        from.setBalance(from.getBalance().subtract(amount).subtract(fee));
        to.setBalance(to.getBalance().add(amount));
        accountRepository.save(from);
        accountRepository.save(to);

        //crear transaccion
        Transaction transaction = new Transaction();
        transaction.setType("TRANSFER");
        transaction.setSourceAccountId(fromId);
        transaction.setTargetAccountId(toId);
        transaction.setAmount(amount);
        transaction.setFee(fee);
        transaction.setStatus("EXECUTED");

        return transactionRepository.save(transaction);

    }
    

}
