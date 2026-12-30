package com.example.assistente_financeiro.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Entity
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A descrição é obrigatória")
    private String descricao;
    @Positive(message = "O valor deve ser um número positivo")
    private double valor;
    
    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipo;

   public Movimentacao() {
}

public Movimentacao(Long id, String descricao, double valor, TipoMovimentacao tipo) {
    this.id = id;
    this.descricao = descricao;
    this.valor = valor;
    this.tipo = tipo;
}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

   public TipoMovimentacao getTipo() {
    return tipo;
}

    public void setTipo(TipoMovimentacao tipo) {
        this.tipo = tipo;
    }
}
