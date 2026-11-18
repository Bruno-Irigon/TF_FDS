package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJPA_ItfRep extends JpaRepository<PedidoModel, Long> {
    // conta os pedidos do cliente pagos depois da data
    long countByClienteCpfAndDataHoraPagamentoAfter(String cpf, LocalDateTime data);
}
