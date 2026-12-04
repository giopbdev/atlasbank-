package com.atlas.bank.infraestructure.adapter.in.rest;

import com.atlas.bank.application.command.TransferMoneyCommand;
import com.atlas.bank.application.port.in.GetTransactionByAccountUseCase;
import com.atlas.bank.application.port.in.TransferManyUseCase;
import com.atlas.bank.application.query.GetAccountStatementQuery;
import com.atlas.bank.application.query.TransactionReadModel;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.TransactionMapper;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.TransactionResponse;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.TransferRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

  private final TransferManyUseCase transferMoneyUseCase;
  private final GetTransactionByAccountUseCase getTransactionByAccountUseCase;
  private final TransactionMapper transactionMapper;

  // @PostMapping("/transfer")
  // public ResponseEntity<Transaction> createTransactio(
  // @RequestParam("fromId") Long fromId,
  // @RequestParam("toId") Long toId,
  // @RequestParam("amount") BigDecimal amount) {

  // return ResponseEntity.ok(transferService.execute(fromId, toId, amount));
  // }

  @PostMapping("/tranfer")
  public ResponseEntity<TransactionResponse> transfer(@Valid @RequestBody TransferRequest request) {

    var command = TransferMoneyCommand.builder()
                                .toId(request.getToAccountId())
                                .fromId(request.getFromAccountId())
                                .amount(request.getAmount())
                                .build();
    var transaction =
        transferMoneyUseCase.tranfer(command);

    return ResponseEntity.ok(transactionMapper.toResponse(transaction));
  }

  @GetMapping("/{id}/transactions")
  public ResponseEntity<List<TransactionReadModel>> getTransactions(@PathVariable("{id}") Long id) {

    var query =GetAccountStatementQuery.builder()
            .accountId(id)
            .build();
            
    var response = this.getTransactionByAccountUseCase.getByAccountId(query)
            .stream()
            .toList();
    return ResponseEntity.ok(response);
  }
}
