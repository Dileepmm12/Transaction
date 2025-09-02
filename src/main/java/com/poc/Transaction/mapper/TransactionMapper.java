package com.poc.Transaction.mapper;

import com.poc.Transaction.dto.TransactionDTO;
import com.poc.Transaction.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    TransactionMapper INSTANCE = Mappers.getMapper(TransactionMapper.class);

    TransactionDTO toDto(Transaction transaction);
    Transaction toEntity(TransactionDTO dto);
}
