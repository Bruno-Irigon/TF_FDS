package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.StatusPedidoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component
public class StatusPedidoUC {
    private PedidoService pedidoService;

    @Autowired
    public StatusPedidoUC(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }

    public StatusPedidoResponse run(long idPedido){
        Pedido pedido = pedidoService.recuperaPedido(idPedido);
        return new StatusPedidoResponse(pedido, pedidoService.recuperaHistorico(idPedido));
    }
}
