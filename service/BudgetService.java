package com.orcamento.ia.service;

import com.orcamento.ia.model.Transaction;
import com.orcamento.ia.model.TransactionType;
import com.orcamento.ia.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BudgetService {

    private final TransactionRepository repository;

    public BudgetService(TransactionRepository repository) {

        this.repository = repository;
    }

    public BigDecimal calculateBalance() {

        BigDecimal balance = BigDecimal.ZERO;

        for (Transaction transaction : repository.findAll()) {

            if (transaction.getType() == TransactionType.RECEITA) {

                balance = balance.add(
                        transaction.getAmount()
                );

            } else if (transaction.getType() == TransactionType.DESPESA) {

                balance = balance.subtract(
                        transaction.getAmount()
                );
            }
        }

        return balance;
    }
}