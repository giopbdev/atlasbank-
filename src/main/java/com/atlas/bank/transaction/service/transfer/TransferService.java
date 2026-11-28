package com.atlas.bank.transaction.service.transfer;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.account.model.Account;
import com.atlas.bank.account.repository.DomainAccountRepository;
import com.atlas.bank.transaction.model.Transaction;
import com.atlas.bank.transaction.repository.TransactionRepository;
import com.atlas.bank.transaction.service.domain.TransferDomainService;
import com.atlas.bank.transaction.service.factory.TransactionFactory;
import com.atlas.bank.transaction.service.fee.FeeCalculator;
import com.atlas.bank.transaction.validation.chain.TransferValidator;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService extends TransactionProcesor<TransferContext>
    implements ITransferService {

  private final DomainAccountRepository accountRepository;
  // Patron Strategy
  private final List<FeeCalculator> feeCalculators;
  private final List<TransferValidator> validators;
  private final TransferDomainService transferDomainService;

  public TransferService(
      TransactionRepository transactionRepository,
      DomainAccountRepository accountRepository,
      List<FeeCalculator> feeCalculators,
      List<TransferValidator> validators,
      TransferDomainService transferDomainService) {
    super(transactionRepository);
    this.accountRepository = accountRepository;
    this.feeCalculators = feeCalculators;
    this.validators = validators;
    this.transferDomainService = transferDomainService;
  }

  @Override
  @Transactional
  public Transaction execute(Long fromId, Long toId, BigDecimal amount) {

    // Buscar cuentes;
    Account from =
        accountRepository.findById(fromId).orElseThrow(() -> new AccountNotFoundException(fromId));
    Account to =
        accountRepository.findById(toId).orElseThrow(() -> new AccountNotFoundException(toId));

    // Ejecutar el template method -> valida, calcula comision (fee), ejecutar, guardar comision
    Transaction transaction = process(new TransferContext(from, to, amount));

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
