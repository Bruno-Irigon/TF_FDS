package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.ItemPedidoRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.PedidoRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.SubmeterPedidoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CardapioService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.EstoqueService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component
public class SubmeterPedidoUC {
    private PedidoService pedidoService;
    private CardapioService cardapioService;
    private EstoqueService estoqueService;

    @Autowired
    public SubmeterPedidoUC(PedidoService pedidoService, CardapioService cardapioService,
                            EstoqueService estoqueService){
        this.pedidoService = pedidoService;
        this.cardapioService = cardapioService;
        this.estoqueService = estoqueService;
    }

    public SubmeterPedidoResponse run(PedidoRequest request){
        if (request.itens() == null) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        // monta os itens do pedido a partir dos produtos do cardapio corrente
        List<ItemPedido> itens = new ArrayList<>();
        for (ItemPedidoRequest itemReq : request.itens()) {
            Produto produto = cardapioService.recuperaProdutoCardapioCorrente(itemReq.idProduto());
            if (produto == null) {
                throw new IllegalArgumentException("Produto " + itemReq.idProduto() + " nao esta no cardapio");
            }
            itens.add(new ItemPedido(produto, itemReq.quantidade()));
        }
        Pedido pedido = pedidoService.criaPedido(request.cpfCliente(), itens);

        // verifica se tem ingrediente para todos os itens
        List<ItemPedido> faltando = estoqueService.itensSemEstoque(itens);
        if (!faltando.isEmpty()) {
            // pedido negado: volta como NOVO com os itens que nao podem ser atendidos
            return new SubmeterPedidoResponse(pedido, faltando);
        }
        pedido = pedidoService.aprova(pedido);
        return new SubmeterPedidoResponse(pedido, List.of());
    }
}
