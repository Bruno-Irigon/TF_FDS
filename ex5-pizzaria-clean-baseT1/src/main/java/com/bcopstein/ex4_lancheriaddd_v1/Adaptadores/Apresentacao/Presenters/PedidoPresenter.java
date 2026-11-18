package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters;

import java.util.List;

// valores em centavos, igual ao preco dos produtos
public record PedidoPresenter(long id, String status, String cliente, List<ItemPedidoPresenter> itens,
                              double valor, double desconto, double impostos, double valorCobrado,
                              List<String> itensNaoAtendidos) {}
