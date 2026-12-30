package com.example.assistente_financeiro.controller;

import com.example.assistente_financeiro.service.WhisperService;
import com.example.assistente_financeiro.service.AssistenteIAService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/ia")
public class AudioController {

    private final WhisperService whisperService;
    private final AssistenteIAService assistenteIAService;

    public AudioController(
            WhisperService whisperService,
            AssistenteIAService assistenteIAService) {

        this.whisperService = whisperService;
        this.assistenteIAService = assistenteIAService;
    }

    @PostMapping(value = "/comando-voz",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, String> comandoVoz(
            @RequestParam("arquivo") MultipartFile arquivo)
            throws IOException, InterruptedException {

        if (arquivo.isEmpty()) {
            throw new IllegalArgumentException("O arquivo está vazio.");
        }

        Path audio = Files.createTempFile("audio-", ".wav");

        try {
            arquivo.transferTo(audio);

            String transcricao = whisperService.transcrever(audio);

            String resposta = assistenteIAService.conversar(transcricao);

            return Map.of(
                    "transcricao", transcricao,
                    "resposta", resposta
            );

        } finally {
            Files.deleteIfExists(audio);
        }
    }
}