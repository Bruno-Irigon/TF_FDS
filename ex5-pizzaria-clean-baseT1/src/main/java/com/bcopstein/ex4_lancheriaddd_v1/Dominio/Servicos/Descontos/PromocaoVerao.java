package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

@Component
public class PromocaoVerao implements PoliticaDesconto {

    @Override
    public String getCodigo() {
        return "PromocaoVerao";
    }

    @Override
    public String getDescricao() {
        return "10% em todos os pedidos";
    }

    @Override
    public double calculaDesconto(Pedido pedido) {
        return pedido.getValor() * 0.10;
    }
}
