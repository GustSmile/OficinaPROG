package com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "extratos_pagamento")
public class ExtratoPagamentoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeFuncionario;
    private String nomeCargo;
    private double salarioBase;
    private int cargaHoraria;
    
    private int horasTrabalhadas;
    private int horasCalculadas;
    private boolean isHoraExtra;
    
    private double valorPagamentoFinal;

    public ExtratoPagamentoJpaEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeFuncionario() { return nomeFuncionario; }
    public void setNomeFuncionario(String nomeFuncionario) { this.nomeFuncionario = nomeFuncionario; }

    public String getNomeCargo() { return nomeCargo; }
    public void setNomeCargo(String nomeCargo) { this.nomeCargo = nomeCargo; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }

    public int getHorasTrabalhadas() { return horasTrabalhadas; }
    public void setHorasTrabalhadas(int horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }

    public int getHorasCalculadas() { return horasCalculadas; }
    public void setHorasCalculadas(int horasCalculadas) { this.horasCalculadas = horasCalculadas; }

    public boolean isHoraExtra() { return isHoraExtra; }
    public void setHoraExtra(boolean isHoraExtra) { this.isHoraExtra = isHoraExtra; }

    public double getValorPagamentoFinal() { return valorPagamentoFinal; }
    public void setValorPagamentoFinal(double valorPagamentoFinal) { this.valorPagamentoFinal = valorPagamentoFinal; }
}
