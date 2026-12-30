package com.example.assistente_financeiro.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class AssistenteIAService {

    private final ChatClient chatClient;
    private final MovimentacaoService movimentacaoService;

    public AssistenteIAService(
            ChatClient.Builder builder,
            MovimentacaoService movimentacaoService) {

        this.chatClient = builder.build();
        this.movimentacaoService = movimentacaoService;
    }

    public String conversar(String mensagem) {

        return chatClient.prompt()
                .user(mensagem)
                .tools(this)
                .call()
                .content();
    }

   @Tool(description = "Consulta o total de receitas financeiras do usuário")
public String consultarReceitas() {

    double total = movimentacaoService.calcularTotalReceitas();

    return "O total de receitas é R$ " + total;
}

 @Tool(description = "Consulta o total de despesas financeiras do usuário")
public String consultarDespesas() {

    double total = movimentacaoService.calcularTotalDespesas();

    return "O total de despesas é R$ " + total;
}
}