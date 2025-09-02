package com.poc.Transaction.service;

import com.poc.Transaction.dto.TransactionDTO;
import com.poc.Transaction.entity.Transaction;
import com.poc.Transaction.mapper.TransactionMapper;
import com.poc.Transaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;
    private final TransactionMapper mapper;

    public TransactionService(TransactionRepository repository, TransactionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public TransactionDTO createTransaction(TransactionDTO dto) {
        Transaction entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    public List<TransactionDTO> getAllTransactions() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public TransactionDTO getTransactionById(Long id) {
        return repository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    public TransactionDTO updateTransaction(Long id, TransactionDTO dto) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transaction.setTransactionsType(dto.getTransactionsType());
        transaction.setCurStat(dto.getCurStat());
        transaction.setOrigStat(dto.getOrigStat());
        transaction.setRefId(dto.getRefId());
        return mapper.toDto(repository.save(transaction));
    }

    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }
}
