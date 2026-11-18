package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests;

import java.util.List;

// por enquanto o cliente e identificado pelo cpf (ainda nao tem autenticacao)
public record PedidoRequest(String cpfCliente, List<ItemPedidoRequest> itens) { }
