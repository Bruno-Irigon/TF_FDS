package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ClientesRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.PedidosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.MudancaStatus;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

@Service
public class PedidoService {
    private PedidosRepository pedidosRepository;
    private ClientesRepository clientesRepository;
    private EstoqueService estoqueService;
    private DescontosService descontosService;
    private ImpostosService impostosService;

    @Autowired
    public PedidoService(PedidosRepository pedidosRepository, ClientesRepository clientesRepository,
                         EstoqueService estoqueService, DescontosService descontosService,
                         ImpostosService impostosService){
        this.pedidosRepository = pedidosRepository;
        this.clientesRepository = clientesRepository;
        this.estoqueService = estoqueService;
        this.descontosService = descontosService;
        this.impostosService = impostosService;
    }

    // verifica a consistencia e monta o pedido com status NOVO (ainda nao grava no banco)
    public Pedido criaPedido(String cpfCliente, List<ItemPedido> itens){
        Cliente cliente = clientesRepository.recuperaPorCpf(cpfCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente " + cpfCliente + " nao existe");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        double valor = 0;
        for (ItemPedido item : itens) {
            if (item.getQuantidade() <= 0) {
                throw new IllegalArgumentException("Quantidade invalida para o item " + item.getItem().getId());
            }
            valor += item.getItem().getPreco() * item.getQuantidade();
        }
        return new Pedido(0, cliente, null, itens, Pedido.Status.NOVO, valor, 0, 0, 0);
    }

    // calcula os valores, baixa o estoque e grava o pedido como APROVADO
    public Pedido aprova(Pedido pedido){
        double desconto = descontosService.calculaDesconto(pedido);
        double impostos = impostosService.calculaImposto(pedido.getValor());
        pedido.setDesconto(desconto);
        pedido.setImpostos(impostos);
        // custo final = itens - desconto + imposto
        pedido.setValorCobrado(pedido.getValor() - desconto + impostos);

        estoqueService.baixaEstoque(pedido.getItens());

        Pedido salvo = pedidosRepository.salva(pedido);
        pedidosRepository.atualizaStatus(salvo.getId(), Pedido.Status.NOVO);
        pedidosRepository.atualizaStatus(salvo.getId(), Pedido.Status.APROVADO);
        salvo.setStatus(Pedido.Status.APROVADO);
        return salvo;
    }

    public Pedido recuperaPedido(long id){
        Pedido pedido = pedidosRepository.recuperaPorId(id);
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido " + id + " nao existe");
        }
        return pedido;
    }

    public List<MudancaStatus> recuperaHistorico(long id){
        return pedidosRepository.recuperaHistorico(id);
    }
}
