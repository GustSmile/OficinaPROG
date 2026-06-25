package com.FolhaPagamento.FolhaPagamento.infrastructure.controllers;

import com.FolhaPagamento.FolhaPagamento.application.usecases.GerarFolhaPagamentoUseCase;
import com.FolhaPagamento.FolhaPagamento.domain.entities.ExtratoPagamento;
import com.FolhaPagamento.FolhaPagamento.domain.repositories.ExtratoPagamentoRepository;
import com.FolhaPagamento.FolhaPagamento.infrastructure.dto.PagamentoRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pagamento")
public class FolhaPagamentoController {

    private final GerarFolhaPagamentoUseCase gerarFolhaPagamentoUseCase;
    private final ExtratoPagamentoRepository extratoRepository;

    public FolhaPagamentoController(GerarFolhaPagamentoUseCase gerarFolhaPagamentoUseCase, ExtratoPagamentoRepository extratoRepository) {
        this.gerarFolhaPagamentoUseCase = gerarFolhaPagamentoUseCase;
        this.extratoRepository = extratoRepository;
    }

    @PostMapping("/calcular")
    public ResponseEntity<ExtratoPagamento> calcularPagamento(@RequestBody PagamentoRequestDTO request) {
        ExtratoPagamento extrato = gerarFolhaPagamentoUseCase.executar(
                request.getNomeFuncionario(),
                request.getNomeCargo(),
                request.getCargaHoraria(),
                request.getSalarioBase(),
                request.getHorasTrabalhadas()
        );
        return ResponseEntity.ok(extrato);
    }

    @GetMapping
    public ResponseEntity<List<ExtratoPagamento>> listarExtratos() {
        return ResponseEntity.ok(extratoRepository.listarTodos());
    }
}
