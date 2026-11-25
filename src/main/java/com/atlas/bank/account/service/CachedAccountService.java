package com.atlas.bank.account.service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.atlas.bank.account.model.Account;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@Primary
public class CachedAccountService implements IAccountService {

    private final IAccountService delegate;
    private final Map<Long, Account> cache = new  ConcurrentHashMap<>();



    public CachedAccountService(@Qualifier("auditableAccountService") IAccountService delegate) {
        this.delegate = delegate;
    }

    @Override
    public Account create(Account account) {

        Account created = delegate.create(account);
        cache.put(created.getId(), created);
        log.info("Cuenta {} agregada al cache", created.getId());
        return created;
    }

    @Override
    public List<Account> findAll() {

        return delegate.findAll();
    }

    @Override
    public Account findById(Long id) {

        Account cached = cache.get(id);

        if(cached != null){
            log.info("Cuenta {} encontrada en cache -No se llama al servicio real! ", id);
            return cached;
        }
        log.info("Cuanta {} no esta en cache  - delegando al servicio real! ", id);
        Account account = delegate.findById(id);
        cache.put(id,    account);
        return account;
    }

}
