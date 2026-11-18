package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

// se itensNaoAtendidos nao estiver vazia o pedido foi negado por falta de ingredientes
public record SubmeterPedidoResponse(Pedido pedido, List<ItemPedido> itensNaoAtendidos) {
    public boolean aprovado() {
        return itensNaoAtendidos.isEmpty();
    }
}
