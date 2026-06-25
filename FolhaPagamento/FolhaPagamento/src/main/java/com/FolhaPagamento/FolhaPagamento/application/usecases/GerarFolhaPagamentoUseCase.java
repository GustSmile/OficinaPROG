package com.FolhaPagamento.FolhaPagamento.application.usecases;

import com.FolhaPagamento.FolhaPagamento.domain.entities.Cargo;
import com.FolhaPagamento.FolhaPagamento.domain.entities.ExtratoPagamento;
import com.FolhaPagamento.FolhaPagamento.domain.entities.Funcionario;
import com.FolhaPagamento.FolhaPagamento.domain.repositories.ExtratoPagamentoRepository;
import com.FolhaPagamento.FolhaPagamento.domain.services.CalculadoraPagamentoService;
import org.springframework.stereotype.Service;

@Service
public class GerarFolhaPagamentoUseCase {

    private final CalculadoraPagamentoService calculadoraService;
    private final ExtratoPagamentoRepository extratoRepository;

    public GerarFolhaPagamentoUseCase(ExtratoPagamentoRepository extratoRepository) {
        this.calculadoraService = new CalculadoraPagamentoService();
        this.extratoRepository = extratoRepository;
    }

    public ExtratoPagamento executar(String nomeFuncionario, String nomeCargo, int cargaHoraria, double salarioBase, int horasTrabalhadas) {
        Cargo cargo = new Cargo(nomeCargo, cargaHoraria, salarioBase);
        Funcionario funcionario = new Funcionario(nomeFuncionario, cargo);
        
        ExtratoPagamento extrato = calculadoraService.calcularFolha(funcionario, horasTrabalhadas);
        
        return extratoRepository.salvar(extrato);
    }
}
