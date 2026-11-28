package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.time.LocalDateTime;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.MudancaStatus;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "historico_pedido")
public class HistoricoPedidoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pedidoId;

    @Enumerated(EnumType.STRING)
    private Pedido.Status status;

    private LocalDateTime dataHora;

    protected HistoricoPedidoModel() {}

    public HistoricoPedidoModel(Long pedidoId, Pedido.Status status, LocalDateTime dataHora) {
        this.pedidoId = pedidoId;
        this.status = status;
        this.dataHora = dataHora;
    }

    public MudancaStatus toMudancaStatus() {
        return new MudancaStatus(status, dataHora);
    }

    public Long getPedidoId() { return pedidoId; }
}
