
package com.example.assistente_financeiro.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class PiperService {

    @Value("${piper.executable}")
    private String executavel;

    @Value("${piper.model}")
    private String modelo;

    @Value("${piper.config}")
    private String configuracao;

    public Path gerarAudio(String texto)
            throws IOException, InterruptedException {

        Path audio = Files.createTempFile("resposta-", ".wav");

        ProcessBuilder processo = new ProcessBuilder(
                executavel,
                "-m", modelo,
                "-c", configuracao,
                "-f", audio.toAbsolutePath().toString()
        );

        processo.redirectErrorStream(true);

        Process resultado = processo.start();

        resultado.getOutputStream().write(
                texto.getBytes(StandardCharsets.UTF_8)
        );

        resultado.getOutputStream().close();

        String logs = new String(
                resultado.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );

        int codigo = resultado.waitFor();

        if (codigo != 0 || !Files.exists(audio)
                || Files.size(audio) == 0) {
            Files.deleteIfExists(audio);
            throw new IOException("Erro ao gerar áudio: " + logs);
        }

        return audio;
    }
}
