package com.example.assistente_financeiro.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class WhisperService {

    @Value("${whisper.executable}")
    private String executavel;

    @Value("${whisper.model}")
    private String modelo;

    public String transcrever(Path arquivoAudio)
            throws IOException, InterruptedException {

        Path arquivoSaida = Files.createTempFile("transcricao-", "");

        try {
            ProcessBuilder processo = new ProcessBuilder(
                    executavel,
                    "-m", modelo,
                    "-f", arquivoAudio.toAbsolutePath().toString(),
                    "-l", "pt",
                    "-otxt",
                    "-of", arquivoSaida.toString()
            );

            processo.redirectErrorStream(true);

            Process resultado = processo.start();

            String logs = new String(
                    resultado.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            int codigo = resultado.waitFor();

            Path arquivoTexto = Path.of(arquivoSaida + ".txt");

            if (codigo != 0 || !Files.exists(arquivoTexto)) {
                throw new IOException("Erro na transcrição: " + logs);
            }

            return Files.readString(arquivoTexto);

        } finally {
            Files.deleteIfExists(arquivoSaida);
            Files.deleteIfExists(Path.of(arquivoSaida + ".txt"));
        }
    }
}