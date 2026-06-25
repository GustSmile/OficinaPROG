package com.FolhaPagamento.FolhaPagamento.domain.repositories;

import com.FolhaPagamento.FolhaPagamento.domain.entities.ExtratoPagamento;
import java.util.List;

public interface ExtratoPagamentoRepository {
    ExtratoPagamento salvar(ExtratoPagamento extratoPagamento);
    List<ExtratoPagamento> listarTodos();
}
