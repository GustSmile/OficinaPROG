package com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.repositories;

import com.FolhaPagamento.FolhaPagamento.infrastructure.persistence.models.ExtratoPagamentoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataExtratoPagamentoRepository extends JpaRepository<ExtratoPagamentoJpaEntity, Long> {
}
