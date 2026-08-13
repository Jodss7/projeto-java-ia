package com.orcamento.ia.controller;

import com.orcamento.ia.dto.ApiResponse;
import com.orcamento.ia.model.AiCommand;
import com.orcamento.ia.model.Transaction;
import com.orcamento.ia.repository.TransactionRepository;
import com.orcamento.ia.service.AiCommandService;
import com.orcamento.ia.service.AudioTranscriptionService;
import com.orcamento.ia.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AudioController {

    private final AudioTranscriptionService transcriptionService;
    private final AiCommandService aiCommandService;
    private final TransactionService transactionService;
    private final TransactionRepository transactionRepository;

    public AudioController(
            AudioTranscriptionService transcriptionService,
            AiCommandService aiCommandService,
            TransactionService transactionService,
            TransactionRepository transactionRepository) {

        this.transcriptionService = transcriptionService;
        this.aiCommandService = aiCommandService;
        this.transactionService = transactionService;
        this.transactionRepository = transactionRepository;
    }

    /*
     * Endpoint responsável por receber o áudio.
     */
    @PostMapping("/audio")
    public ResponseEntity<ApiResponse> processAudio(
            @RequestParam("audio") MultipartFile audio) {

        /*
         * 1. Áudio → Texto
         */
        String text = transcriptionService.transcribe(audio);

        /*
         * 2. Texto → Comando interpretado pela IA
         */
        AiCommand command =
                aiCommandService.processCommand(text);

        /*
         * 3. Executa a função da aplicação
         */
        Transaction transaction =
                transactionService.create(command);

        /*
         * 4. Cria a resposta para o usuário
         */
        String response = String.format(
                "Registrei uma despesa de R$ %.2f em %s.",
                transaction.getAmount(),
                transaction.getDescription()
        );

        return ResponseEntity.ok(
                new ApiResponse(response)
        );
    }

    /*
     * Endpoint para consultar todas as transações.
     */
    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getTransactions() {

        return ResponseEntity.ok(
                transactionRepository.findAll()
        );
    }
}