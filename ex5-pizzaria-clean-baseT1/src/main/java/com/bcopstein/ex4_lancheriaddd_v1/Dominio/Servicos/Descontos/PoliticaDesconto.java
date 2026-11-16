package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface PoliticaDesconto {
    String getCodigo();
    String getDescricao();
    double calculaDesconto(Pedido pedido);
}
