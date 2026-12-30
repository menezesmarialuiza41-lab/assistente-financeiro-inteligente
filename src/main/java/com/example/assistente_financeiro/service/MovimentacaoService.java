
package com.example.assistente_financeiro.service;

import com.example.assistente_financeiro.model.Movimentacao;
import com.example.assistente_financeiro.model.TipoMovimentacao;
import com.example.assistente_financeiro.repository.MovimentacaoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository repository;

    public MovimentacaoService(MovimentacaoRepository repository) {
        this.repository = repository;
    }

    public void adicionar(Movimentacao movimentacao) {
        repository.save(movimentacao);
    }

    public List<Movimentacao> listar() {
        return repository.findAll();
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    public boolean editar(Long id, Movimentacao novaMovimentacao) {
        return repository.findById(id).map(movimentacao -> {
            movimentacao.setDescricao(novaMovimentacao.getDescricao());
            movimentacao.setValor(novaMovimentacao.getValor());
            movimentacao.setTipo(novaMovimentacao.getTipo());

            repository.save(movimentacao);
            return true;
        }).orElse(false);
    }

    public double calcularSaldo() {
        double saldo = 0;

        for (Movimentacao movimentacao : listar()) {
            if (movimentacao.getTipo() == TipoMovimentacao.RECEITA) {
                saldo += movimentacao.getValor();
            } else if (movimentacao.getTipo() == TipoMovimentacao.DESPESA) {
                saldo -= movimentacao.getValor();
            }
        }

        return saldo;
    }

    public double calcularTotalReceitas() {
        double total = 0;

        for (Movimentacao movimentacao : listar()) {
            if (movimentacao.getTipo() == TipoMovimentacao.RECEITA) {
                total += movimentacao.getValor();
            }
        }

        return total;
    }

    public double calcularTotalDespesas() {
        double total = 0;

        for (Movimentacao movimentacao : listar()) {
            if (movimentacao.getTipo() == TipoMovimentacao.DESPESA) {
                total += movimentacao.getValor();
            }
        }

        return total;
    }
}
