package com.atlas.bank.account.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.atlas.bank.account.model.Account;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createAt", ignore = true)
    Account toEntity(CreateAccountRequest request); 
    
    AccountResponse toResponse(Account account); 
}
