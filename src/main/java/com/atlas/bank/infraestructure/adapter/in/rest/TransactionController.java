package com.atlas.bank.infraestructure.adapter.in.rest;

import com.atlas.bank.application.port.in.GetTransactionByAccountUseCase;
import com.atlas.bank.application.port.in.TransferManyUseCase;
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

    var transaction =
        transferMoneyUseCase.tranfer(
            request.getFromAccountId(), request.getToAccountId(), request.getAmount());

    return ResponseEntity.ok(transactionMapper.toResponse(transaction));
  }

  @GetMapping("/{id}/transactions")
  public ResponseEntity<List<TransactionResponse>> getTransactions(@PathVariable("{id}") Long id) {
    return ResponseEntity.ok(
        this.getTransactionByAccountUseCase.getByAccountId(id).stream()
            .map(transactionMapper::toResponse)
            .toList());
  }
}
