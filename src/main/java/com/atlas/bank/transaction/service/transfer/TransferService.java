package com.atlas.bank.transaction.service.transfer;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.account.model.Account;
import com.atlas.bank.account.repository.AccountRepository;
import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.repository.TransactionRepository;
import com.atlas.bank.transaction.service.event.TransactionExecutedEvent;
import com.atlas.bank.transaction.service.factory.TransactionFactory;
import com.atlas.bank.transaction.service.fee.FeeCalculator;
import com.atlas.bank.transaction.validation.chain.TransferValidator;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService extends TransactionProcesor<TransferContext>
    implements ITransferService {

  private final AccountRepository accountRepository;
  // Patron Strategy
  private final List<FeeCalculator> feeCalculators;
  private final ApplicationEventPublisher eventPublisher;
  private final List<TransferValidator> validators;



  public TransferService(
      TransactionRepository transactionRepository,
      AccountRepository accountRepository,
      List<FeeCalculator> feeCalculators,
      ApplicationEventPublisher eventPublisher,
      List<TransferValidator> validators) {

    super(transactionRepository);
    this.accountRepository = accountRepository;
    this.feeCalculators = feeCalculators;
    this.eventPublisher = eventPublisher;
    this.validators = validators;
  }

  @Override
  @Transactional
  public Transaction execute(Long fromId, Long toId, BigDecimal amount) {

    // Buscar cuentes;
    Account from = accountRepository.findById(fromId)
              .orElseThrow(() -> new AccountNotFoundException(fromId));
    Account to = accountRepository.findById(toId)
              .orElseThrow(() -> new AccountNotFoundException(toId));

    // Ejecutar
    Transaction transaction = process(new TransferContext(from, to, amount));

    transaction.advanceTo(transaction.getState().validate());
    transaction.advanceTo(transaction.getState().execute());
    transactionRepository.save(transaction);

    System.out.println("Publish! ");
    eventPublisher.publishEvent(
        new TransactionExecutedEvent(
            transaction.getId(),
            transaction.getType().name(),
            transaction.getSourceAccountId(),
            transaction.getTargetAccountId(),
            transaction.getAmount(),
            transaction.getFee()));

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

    // Actualizacion de saldos
    context.from().setBalance(context.from().getBalance().subtract(context.amount()).subtract(fee));
    context.to().setBalance(context.to().getBalance().add(context.amount()));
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
