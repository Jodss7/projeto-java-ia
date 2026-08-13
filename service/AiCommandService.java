package com.orcamento.ia.service;

import com.orcamento.ia.model.AiCommand;
import com.orcamento.ia.model.TransactionType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AiCommandService {

    public AiCommand processCommand(String text) {

        AiCommand command = new AiCommand();

        text = text.toLowerCase();

        /*
         * Identifica uma despesa
         */
        if (text.contains("gastei")
                || text.contains("paguei")
                || text.contains("comprei")) {

            command.setIntent("CREATE_TRANSACTION");

            command.setType(TransactionType.DESPESA);

            command.setAmount(
                    extractAmount(text)
            );

            command.setDescription(
                    extractDescription(text)
            );

            return command;
        }

        /*
         * Identifica uma receita
         */
        if (text.contains("recebi")
                || text.contains("ganhei")) {

            command.setIntent("CREATE_TRANSACTION");

            command.setType(TransactionType.RECEITA);

            command.setAmount(
                    extractAmount(text)
            );

            command.setDescription(
                    extractDescription(text)
            );

            return command;
        }

        /*
         * Identifica consulta de saldo
         */
        if (text.contains("saldo")) {

            command.setIntent("GET_BALANCE");

            return command;
        }

        throw new IllegalArgumentException(
                "Não foi possível identificar o comando."
        );
    }

    private BigDecimal extractAmount(String text) {

        String numbers = text
                .replaceAll("[^0-9,]", "")
                .replace(",", ".");

        if (numbers.isEmpty()) {

            throw new IllegalArgumentException(
                    "Não foi possível identificar o valor."
            );
        }

        return new BigDecimal(numbers);
    }

    private String extractDescription(String text) {

        if (text.contains("mercado")) {
            return "Mercado";
        }

        if (text.contains("alimentação")) {
            return "Alimentação";
        }

        if (text.contains("transporte")) {
            return "Transporte";
        }

        if (text.contains("gasolina")) {
            return "Gasolina";
        }

        return "Outros";
    }
}