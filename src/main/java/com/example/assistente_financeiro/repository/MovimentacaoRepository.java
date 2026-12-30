package com.example.assistente_financeiro.repository;

import com.example.assistente_financeiro.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

}