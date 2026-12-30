package com.example.assistente_financeiro.controller;

import com.example.assistente_financeiro.model.Movimentacao;
import com.example.assistente_financeiro.service.MovimentacaoService;
import com.example.assistente_financeiro.model.ResumoFinanceiro;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService service;

    public MovimentacaoController(MovimentacaoService service) {
        this.service = service;
    }

    @PostMapping
    public String adicionar(@Valid @RequestBody Movimentacao movimentacao) {
        service.adicionar(movimentacao);
        return "Movimentação cadastrada com sucesso!";
    }

    @GetMapping
    public List<Movimentacao> listar() {
        return service.listar();
    }

    @GetMapping("/saldo")
public double consultarSaldo() {
    return service.calcularSaldo();
}

@GetMapping("/resumo")
public ResumoFinanceiro resumoFinanceiro() {

    double receitas = service.calcularTotalReceitas();
    double despesas = service.calcularTotalDespesas();
    double saldo = service.calcularSaldo();

    return new ResumoFinanceiro(receitas, despesas, saldo);
}

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id) {
        boolean excluido = service.excluir(id);
        if (excluido) {
            return "Movimentação excluída com sucesso!";
        } else {
            return "Movimentação não encontrada.";
        }
    }

    @PutMapping("/{id}")
public String editar(@PathVariable Long id, @Valid @RequestBody Movimentacao novaMovimentacao) {
    boolean editado = service.editar(id, novaMovimentacao);

    if (editado) {
        return "Movimentação editada com sucesso!";
    }

    return "Movimentação não encontrada!";
}
}