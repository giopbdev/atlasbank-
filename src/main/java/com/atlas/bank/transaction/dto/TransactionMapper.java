package com.atlas.bank.transaction.dto;

import org.mapstruct.Mapper;

import com.atlas.bank.transaction.model.Transaction;

@Mapper(componentModel = "spring")
public interface TransactionMapper  {

    TransactionResponse toResponse(Transaction transaction); 
}
