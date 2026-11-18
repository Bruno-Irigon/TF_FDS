package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoPedidoJPA_ItfRep extends JpaRepository<HistoricoPedidoModel, Long> {
    List<HistoricoPedidoModel> findByPedidoIdOrderById(Long pedidoId);
}
