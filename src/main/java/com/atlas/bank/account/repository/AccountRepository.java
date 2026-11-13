package com.atlas.bank.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.atlas.bank.account.model.Account;

public interface AccountRepository  extends JpaRepository<Account, Long>{

}
