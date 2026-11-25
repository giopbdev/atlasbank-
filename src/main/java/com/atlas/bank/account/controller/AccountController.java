package com.atlas.bank.account.controller;

import com.atlas.bank.account.dto.AccountMapper;
import com.atlas.bank.account.dto.AccountResponse;
import com.atlas.bank.account.dto.CreateAccountRequest;
import com.atlas.bank.account.dto.DashboardResponse;
import com.atlas.bank.account.service.AccountDashboardFacade;
import com.atlas.bank.account.service.IAccountService;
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

  private final IAccountService accountService;
  private final AccountMapper accountMapper;
  private final AccountDashboardFacade dashboardFacade;

  @GetMapping("/{id}/dashboard")
  public ResponseEntity<DashboardResponse> getDashboard (@PathVariable Long id) {
      return ResponseEntity.ok(dashboardFacade.getDashboard(id));
  }


  @PostMapping()
  public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {

    var account = accountMapper.toEntity(request);
    var saved = accountService.create(account);
    return ResponseEntity.status(HttpStatus.CREATED).body(accountMapper.toResponse(saved));
  }

  @GetMapping({"", "/findAll"})
  public ResponseEntity<List<AccountResponse>> findAll() {
    var response = accountService.findAll().stream().map(accountMapper::toResponse).toList();
    return new ResponseEntity<List<AccountResponse>>(response, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<AccountResponse> findById(@PathVariable("id") Long id) {
    return ResponseEntity.ok(accountMapper.toResponse(accountService.findById(id)));
  }
}
