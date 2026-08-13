package com.orcamento.ia.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AudioTranscriptionService {

    public String transcribe(MultipartFile audio) {

        if (audio == null || audio.isEmpty()) {

            throw new IllegalArgumentException(
                    "O arquivo de áudio não pode estar vazio."
            );
        }

        /*
         * Futuramente será feita aqui a integração
         * com uma API de Speech-to-Text.
         *
         * Por enquanto estamos simulando a
         * transcrição do áudio.
         */

        return "gastei 50 reais no mercado";
    }
}