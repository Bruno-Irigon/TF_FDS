package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

// pagamento "fake": responde sempre que o pagamento foi efetuado
@Service
public class PagamentoServiceFake implements IPagamentoService {

    @Override
    public boolean efetuaPagamento(Pedido pedido) {
        System.out.println("Pagamento do pedido " + pedido.getId() + " efetuado: " + pedido.getValorCobrado());
        return true;
    }
}
