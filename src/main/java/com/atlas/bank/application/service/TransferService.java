package com.atlas.bank.application.service;

import com.atlas.bank.application.command.TransferMoneyCommand;
import com.atlas.bank.application.port.in.TransferManyUseCase;
import com.atlas.bank.application.port.out.AccountRepositoryPort;
import com.atlas.bank.application.port.out.TransactionRepositoryPort;
import com.atlas.bank.domain.exception.AccountNotFoundException;
import com.atlas.bank.domain.model.account.Account;
import com.atlas.bank.domain.model.transaction.Transaction;
import com.atlas.bank.domain.model.transaction.TransferContext;
import com.atlas.bank.domain.service.TransferDomainService;
import com.atlas.bank.domain.strategy.fee.FeeCalculator;
import com.atlas.bank.domain.validation.TransferValidator;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService extends TransactionProcesor<TransferContext>
    implements TransferManyUseCase {

  private final AccountRepositoryPort accountRepository;
  // Patron Strategy
  private final List<FeeCalculator> feeCalculators;
  private final List<TransferValidator> validators;
  private final TransferDomainService transferDomainService;

  public TransferService(
      TransactionRepositoryPort transactionRepositoryPort,
      AccountRepositoryPort accountRepository,
      List<FeeCalculator> feeCalculators,
      List<TransferValidator> validators,
      TransferDomainService transferDomainService) {
    super(transactionRepositoryPort);
    this.accountRepository = accountRepository;
    this.feeCalculators = feeCalculators;
    this.validators = validators;
    this.transferDomainService = transferDomainService;
  }

  @Override
  @Transactional
  public Transaction tranfer(TransferMoneyCommand command) {

    // Buscar cuentes;
    Account from = accountRepository.findById(command.fromId())
                     .orElseThrow(() -> new AccountNotFoundException(command.fromId()));
    Account to = accountRepository.findById(command.toId())
                     .orElseThrow(() -> new AccountNotFoundException(command.toId()));

    // Ejecutar el template method -> valida, calcula comision (fee), ejecutar,
    // guardar comision
    Transaction transaction = process(new TransferContext(from, to, command.amount()));

    // Avanzar el estado de la transaccion
    transaction.executeTransfer();
    transactionRepository.save(transaction);

    return transaction;
  }

  @Override
  protected void validate(TransferContext context) {

    // Validar que la cuenta este activa
    // Validar los fondos
    // Validar fraude
    validators.forEach(validator -> validator.validate(context));
  }

  @Override
  protected BigDecimal calculateFee(TransferContext context) {

    // Calcular comisiones
    BigDecimal fee =
        feeCalculators.stream()
            .filter(fc -> fc.supports(context.from().getType()))
            .findFirst()
            .orElseThrow(
                () ->
                    new RuntimeException(
                        "No hay calculador para el tipo " + context.from().getType()))
            .calculate(context.amount());

    return fee;
  }

  @Override
  protected void execute(TransferContext context, BigDecimal fee) {

    transferDomainService.transfer(context.from(), context.to(), context.amount(), fee);
    accountRepository.save(context.from());
    accountRepository.save(context.to());
  }

  @Override
  protected Transaction save(TransferContext context, BigDecimal fee) {

    // crear transaccion
    Transaction transaction = TransactionFactory.createTransfer(context, fee);
    return transactionRepository.save(transaction);
  }
}
