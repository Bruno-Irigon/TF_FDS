package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

// 7% para cliente com mais de 3 pedidos nos ultimos 20 dias (regra atual da pizzaria)
@Component
public class DescontoFidelidade implements PoliticaDesconto {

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
        // TODO: precisa do repositorio de pedidos pra contar os pedidos do cliente (UC6)
        return 0;
    }
}
