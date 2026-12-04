package com.atlas.bank.infraestructure.adapter.in.rest;

import com.atlas.bank.application.command.CreateAccountCommad;
import com.atlas.bank.application.facade.AccountDashboardFacade;
import com.atlas.bank.application.port.in.CreateAccountUseCase;
import com.atlas.bank.application.port.in.GetAccountUseCase;
import com.atlas.bank.application.port.in.ListAccountUseCase;
import com.atlas.bank.application.query.DashboardReadModel;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.AccountMapper;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.AccountResponse;
import com.atlas.bank.infraestructure.adapter.in.rest.dto.CreateAccountRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final CreateAccountUseCase createAccount;
    private final ListAccountUseCase listAccountUseCase;
    private final GetAccountUseCase getAccountUseCase;
    private final AccountMapper accountMapper;
    private final AccountDashboardFacade dashboardFacade;

    @GetMapping("/{id}/dashboard")
    public ResponseEntity<DashboardReadModel> getDashboard(@PathVariable Long id) {
        return ResponseEntity.ok(dashboardFacade.getDashboard(id));
    }

    @PostMapping()
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {

        var command = CreateAccountCommad.builder()
                .accountNumber(request.getAccountNumber())
                .ownerName(request.getOwnerName())
                .email(request.getEmail())
                .type(request.getType())
                .balance(request.getBalance())
                .build();

        var saved = createAccount.create(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(accountMapper.toResponse(saved));
    }

    @GetMapping({ "", "/findAll" })
    public ResponseEntity<List<AccountResponse>> findAll() {
        var response = listAccountUseCase.findAll().stream().map(accountMapper::toResponse).toList();
        return new ResponseEntity<List<AccountResponse>>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(accountMapper.toResponse(getAccountUseCase.findById(id)));
    }
}
