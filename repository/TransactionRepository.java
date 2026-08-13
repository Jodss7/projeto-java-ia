package com.orcamento.ia.repository;

import com.orcamento.ia.model.Transaction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {

    private final List<Transaction> transactions = new ArrayList<>();

    private Long sequence = 1L;

    public Transaction save(Transaction transaction) {

        transaction.setId(sequence++);

        transactions.add(transaction);

        return transaction;
    }

    public List<Transaction> findAll() {

        return transactions;
    }
}