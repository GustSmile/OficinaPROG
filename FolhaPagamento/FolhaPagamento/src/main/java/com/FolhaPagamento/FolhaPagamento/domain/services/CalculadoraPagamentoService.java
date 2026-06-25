package com.FolhaPagamento.FolhaPagamento.domain.services;

import com.FolhaPagamento.FolhaPagamento.domain.entities.Cargo;
import com.FolhaPagamento.FolhaPagamento.domain.entities.Funcionario;
import com.FolhaPagamento.FolhaPagamento.domain.entities.ExtratoPagamento;

public class CalculadoraPagamentoService {

    public ExtratoPagamento calcularFolha(Funcionario funcionario, int horasTrabalhadas) {
        Cargo cargo = funcionario.getCargo();
        int cargaHoraria = cargo.getCargaHoraria();
        double salario = cargo.getSalarioBase();
        
        int horasCalculadas = horasTrabalhadas - cargaHoraria;
        boolean isHoraExtra = false;

        if (horasTrabalhadas > cargaHoraria) {
            isHoraExtra = true;
            double horaExtraValor = calcularHoraExtra(cargo, horasCalculadas);
            salario += horaExtraValor;
        } else if (horasTrabalhadas < cargaHoraria) {
            int horasFaltantes = cargaHoraria - horasTrabalhadas;
            horasCalculadas = horasFaltantes;
            isHoraExtra = false;
            double desconto = calcularDesconto(cargo, horasFaltantes);
            salario -= desconto;
        }

        salario = calcularImposto(salario);

        ExtratoPagamento extrato = new ExtratoPagamento();
        extrato.setNomeFuncionario(funcionario.getNome());
        extrato.setNomeCargo(cargo.getNomeCargo());
        extrato.setSalarioBase(cargo.getSalarioBase());
        extrato.setCargaHoraria(cargaHoraria);
        extrato.setHorasTrabalhadas(horasTrabalhadas);
        extrato.setHorasCalculadas(Math.abs(horasCalculadas));
        extrato.setHoraExtra(isHoraExtra);
        extrato.setValorPagamentoFinal(salario);

        return extrato;
    }

    private double calcularHoraExtra(Cargo cargo, int horasExtrasTrabalhadas) {
        double salarioBase = cargo.getSalarioBase();
        int cargaHoraria = cargo.getCargaHoraria();
        // Valor da hora com 50% de acréscimo
        return ((salarioBase / cargaHoraria) * 1.5) * horasExtrasTrabalhadas;
    }

    private double calcularDesconto(Cargo cargo, int horasDescontadas) {
        double salarioBase = cargo.getSalarioBase();
        int cargaHoraria = cargo.getCargaHoraria();
        // Desconto do valor normal da hora
        return (salarioBase / cargaHoraria) * horasDescontadas;
    }

    private double calcularImposto(double salario) {
        double taxaImposto = 0.10;
        return salario - (salario * taxaImposto);
    }
}
