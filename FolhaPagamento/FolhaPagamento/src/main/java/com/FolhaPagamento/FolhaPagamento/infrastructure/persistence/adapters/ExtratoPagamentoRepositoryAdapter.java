package com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.adapters;

import com.FolhaPagamento.FolhaPagamento.domain.entities.ExtratoPagamento;
import com.FolhaPagamento.FolhaPagamento.domain.repositories.ExtratoPagamentoRepository;
import com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.models.ExtratoPagamentoJpaEntity;
import com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.repositories.SpringDataExtratoPagamentoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExtratoPagamentoRepositoryAdapter implements ExtratoPagamentoRepository {

    private final SpringDataExtratoPagamentoRepository springDataRepository;

    public ExtratoPagamentoRepositoryAdapter(SpringDataExtratoPagamentoRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public ExtratoPagamento salvar(ExtratoPagamento extratoPagamento) {
        ExtratoPagamentoJpaEntity entity = toJpaEntity(extratoPagamento);
        ExtratoPagamentoJpaEntity savedEntity = springDataRepository.save(entity);
        return toDomainEntity(savedEntity);
    }

    @Override
    public List<ExtratoPagamento> listarTodos() {
        return springDataRepository.findAll().stream()
                .map(this::toDomainEntity)
                .collect(Collectors.toList());
    }

    private ExtratoPagamentoJpaEntity toJpaEntity(ExtratoPagamento domain) {
        ExtratoPagamentoJpaEntity entity = new ExtratoPagamentoJpaEntity();
        entity.setId(domain.getId());
        entity.setNomeFuncionario(domain.getNomeFuncionario());
        entity.setNomeCargo(domain.getNomeCargo());
        entity.setSalarioBase(domain.getSalarioBase());
        entity.setCargaHoraria(domain.getCargaHoraria());
        entity.setHorasTrabalhadas(domain.getHorasTrabalhadas());
        entity.setHorasCalculadas(domain.getHorasCalculadas());
        entity.setHoraExtra(domain.isHoraExtra());
        entity.setValorPagamentoFinal(domain.getValorPagamentoFinal());
        return entity;
    }

    private ExtratoPagamento toDomainEntity(ExtratoPagamentoJpaEntity entity) {
        ExtratoPagamento domain = new ExtratoPagamento();
        domain.setId(entity.getId());
        domain.setNomeFuncionario(entity.getNomeFuncionario());
        domain.setNomeCargo(entity.getNomeCargo());
        domain.setSalarioBase(entity.getSalarioBase());
        domain.setCargaHoraria(entity.getCargaHoraria());
        domain.setHorasTrabalhadas(entity.getHorasTrabalhadas());
        domain.setHorasCalculadas(entity.getHorasCalculadas());
        domain.setHoraExtra(entity.isHoraExtra());
        domain.setValorPagamentoFinal(entity.getValorPagamentoFinal());
        return domain;
    }
}
