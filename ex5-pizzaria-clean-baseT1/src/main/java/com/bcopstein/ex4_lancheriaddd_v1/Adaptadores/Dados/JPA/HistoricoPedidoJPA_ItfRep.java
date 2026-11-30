package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;
import java.time.LocalDateTime;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoPedidoJPA_ItfRep extends JpaRepository<HistoricoPedidoModel, Long> {
    List<HistoricoPedidoModel> findByPedidoIdOrderById(Long pedidoId);

    // mudancas para um status dentro de um intervalo de data/hora
    List<HistoricoPedidoModel> findByStatusAndDataHoraBetweenOrderByDataHora(
        Pedido.Status status, LocalDateTime inicio, LocalDateTime fim
        );
}