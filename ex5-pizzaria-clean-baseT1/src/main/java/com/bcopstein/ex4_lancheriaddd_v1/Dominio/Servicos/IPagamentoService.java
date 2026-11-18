package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface IPagamentoService {
    // retorna true se o pagamento foi efetuado
    boolean efetuaPagamento(Pedido pedido);
}
