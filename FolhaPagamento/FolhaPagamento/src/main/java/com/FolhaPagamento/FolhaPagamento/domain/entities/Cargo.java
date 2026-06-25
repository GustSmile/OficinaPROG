package com.FolhaPagamento.FolhaPagamento.domain.entities;

public class Cargo {
    private String nomeCargo;
    private int cargaHoraria;
    private double salarioBase;

    public Cargo() {}

    public Cargo(String nomeCargo, int cargaHoraria, double salarioBase) {
        this.nomeCargo = nomeCargo;
        this.cargaHoraria = cargaHoraria;
        this.salarioBase = salarioBase;
    }

    public String getNomeCargo() {
        return nomeCargo;
    }

    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
}
