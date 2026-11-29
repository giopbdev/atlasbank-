package com.atlas.bank.infraestructure.adapter.in.rest.dto;

import com.atlas.bank.domain.model.transaction.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

  TransactionResponse toResponse(Transaction transaction);
}
