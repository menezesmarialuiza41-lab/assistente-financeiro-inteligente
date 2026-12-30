package com.example.assistente_financeiro.model;

public class ResumoFinanceiro {

    private double totalReceitas;
    private double totalDespesas;
    private double saldo;

    public ResumoFinanceiro(double totalReceitas, double totalDespesas, double saldo) {
        this.totalReceitas = totalReceitas;
        this.totalDespesas = totalDespesas;
        this.saldo = saldo;
    }

    public double getTotalReceitas() {
        return totalReceitas;
    }

    public double getTotalDespesas() {
        return totalDespesas;
    }

    public double getSaldo() {
        return saldo;
    }
}