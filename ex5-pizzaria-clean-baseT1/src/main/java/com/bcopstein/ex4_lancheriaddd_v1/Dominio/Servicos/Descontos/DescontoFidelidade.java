package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.PedidosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

// 7% para cliente com mais de 3 pedidos nos ultimos 20 dias (regra atual da pizzaria)
@Component
public class DescontoFidelidade implements PoliticaDesconto {
    private PedidosRepository pedidosRepository;

    @Autowired
    public DescontoFidelidade(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    @Override
    public String getCodigo() {
        return "Fidelidade";
    }

    @Override
    public String getDescricao() {
        return "7% para clientes com mais de 3 pedidos nos ultimos 20 dias";
    }

    @Override
    public double calculaDesconto(Pedido pedido) {
        LocalDateTime desde = LocalDateTime.now().minusDays(20);
        long qtd = pedidosRepository.quantidadePedidosPagos(pedido.getCliente().getCpf(), desde);
        if (qtd > 3) {
            return pedido.getValor() * 0.07;
        }
        return 0;
    }
}
