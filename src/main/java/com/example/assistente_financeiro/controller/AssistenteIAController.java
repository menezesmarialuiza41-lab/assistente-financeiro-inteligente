package com.example.assistente_financeiro.controller;

import com.example.assistente_financeiro.service.AssistenteIAService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ia")
public class AssistenteIAController {

    private final AssistenteIAService assistenteIAService;

    public AssistenteIAController(AssistenteIAService assistenteIAService) {
        this.assistenteIAService = assistenteIAService;
    }

    @PostMapping("/conversar")
    public Map<String, String> conversar(@RequestBody Map<String, String> dados) {

        String mensagem = dados.get("mensagem");

        String resposta = assistenteIAService.conversar(mensagem);

        return Map.of("resposta", resposta);
    }
}