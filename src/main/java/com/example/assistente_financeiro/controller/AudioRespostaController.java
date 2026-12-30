
package com.example.assistente_financeiro.controller;

import com.example.assistente_financeiro.service.AssistenteIAService;
import com.example.assistente_financeiro.service.PiperService;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/ia")
public class AudioRespostaController {

    private final AssistenteIAService assistenteIAService;
    private final PiperService piperService;

    public AudioRespostaController(
            AssistenteIAService assistenteIAService,
            PiperService piperService) {

        this.assistenteIAService = assistenteIAService;
        this.piperService = piperService;
    }

    @PostMapping("/responder-audio")
    public ResponseEntity<FileSystemResource> responderAudio(
            @RequestBody Map<String, String> dados)
            throws IOException, InterruptedException {

        String mensagem = dados.get("mensagem");

        String resposta = assistenteIAService.conversar(mensagem);

        Path audio = piperService.gerarAudio(resposta);

        FileSystemResource arquivo = new FileSystemResource(audio);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=resposta.wav")
                .contentType(MediaType.parseMediaType("audio/wav"))
                .contentLength(Files.size(audio))
                .body(arquivo);
    }
}
