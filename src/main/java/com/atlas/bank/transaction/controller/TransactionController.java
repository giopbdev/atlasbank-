package com.atlas.bank.transaction.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atlas.bank.transaction.dto.TransactionMapper;
import com.atlas.bank.transaction.dto.TransactionResponse;
import com.atlas.bank.transaction.dto.TransferRequest;
import com.atlas.bank.transaction.service.ITransactionQueryService;
import com.atlas.bank.transaction.service.ITransferService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final ITransferService transferService;
    private final ITransactionQueryService transactionQueryService;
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

        var transaction = transferService.execute(
                request.getFromAccountId(),
                request.getToAccountId(),
                request.getAmount());

        return ResponseEntity.ok(transactionMapper.toResponse(transaction));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionResponse>> getTransactions(@PathVariable("{id}") Long id) {
        return ResponseEntity.ok(
                this.transactionQueryService.getByAccountId(id)
                        .stream()
                        .map(transactionMapper::toResponse)
                        .toList());
    }

}
