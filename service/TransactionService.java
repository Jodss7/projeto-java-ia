package com.orcamento.ia.service;

import com.orcamento.ia.model.AiCommand;
import com.orcamento.ia.model.Transaction;
import com.orcamento.ia.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {

        this.repository = repository;
    }

    public Transaction create(AiCommand command) {

        Transaction transaction = new Transaction();

        transaction.setDescription(
                command.getDescription()
        );

        transaction.setAmount(
                command.getAmount()
        );

        transaction.setType(
                command.getType()
        );

        transaction.setDate(
                LocalDateTime.now()
        );

        return repository.save(transaction);
    }
}