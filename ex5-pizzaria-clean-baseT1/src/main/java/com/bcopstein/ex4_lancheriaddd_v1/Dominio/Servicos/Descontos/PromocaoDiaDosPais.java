package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

@Component
public class PromocaoDiaDosPais implements PoliticaDesconto {

    @Override
    public String getCodigo() {
        return "PromocaoDiaDosPais";
    }

    @Override
    public String getDescricao() {
        return "15% para pedidos com 2 ou mais pizzas";
    }

    @Override
    public double calculaDesconto(Pedido pedido) {
        int qtd = 0;
        for (ItemPedido item : pedido.getItens()) {
            qtd += item.getQuantidade();
        }
        if (qtd >= 2) {
            return pedido.getValor() * 0.15;
        }
        return 0;
    }
}
