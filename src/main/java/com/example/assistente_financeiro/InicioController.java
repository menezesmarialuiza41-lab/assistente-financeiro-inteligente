package com.example.assistente_financeiro;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

    @GetMapping("/inicio")
    public String inicio() {
        return "Assistente Financeiro Inteligente funcionando!";
    }
}