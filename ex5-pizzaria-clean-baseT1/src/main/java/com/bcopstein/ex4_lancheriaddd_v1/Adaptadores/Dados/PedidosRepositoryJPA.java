package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ClienteJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ClienteModel;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.HistoricoPedidoJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.HistoricoPedidoModel;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.PedidoJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.PedidoModel;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ProdutoJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ProdutoModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.PedidosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.MudancaStatus;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

@Component
public class PedidosRepositoryJPA implements PedidosRepository {
    private PedidoJPA_ItfRep pedidoRep;
    private HistoricoPedidoJPA_ItfRep historicoRep;
    private ClienteJPA_ItfRep clienteRep;
    private ProdutoJPA_ItfRep produtoRep;

    @Autowired
    public PedidosRepositoryJPA(PedidoJPA_ItfRep pedidoRep, HistoricoPedidoJPA_ItfRep historicoRep,
                                ClienteJPA_ItfRep clienteRep, ProdutoJPA_ItfRep produtoRep) {
        this.pedidoRep = pedidoRep;
        this.historicoRep = historicoRep;
        this.clienteRep = clienteRep;
        this.produtoRep = produtoRep;
    }

    @Override
    @Transactional
    public Pedido salva(Pedido pedido) {
        ClienteModel cliente = clienteRep.findById(pedido.getCliente().getCpf()).orElse(null);
        PedidoModel model = new PedidoModel(cliente, pedido.getStatus(), pedido.getValor(),
                pedido.getImpostos(), pedido.getDesconto(), pedido.getValorCobrado());
        for (ItemPedido item : pedido.getItens()) {
            ProdutoModel produto = produtoRep.findById(item.getItem().getId()).orElse(null);
            model.adicionaItem(produto, item.getQuantidade());
        }
        model = pedidoRep.save(model);
        return model.toPedido();
    }

    @Override
    @Transactional(readOnly = true)
    public Pedido recuperaPorId(long id) {
        PedidoModel model = pedidoRep.findById(id).orElse(null);
        if (model == null) {
            return null;
        }
        return model.toPedido();
    }

    @Override
    @Transactional
    public void atualizaStatus(long idPedido, Pedido.Status status) {
        PedidoModel model = pedidoRep.findById(idPedido).orElse(null);
        if (model == null) {
            return;
        }
        model.setStatus(status);
        pedidoRep.save(model);
        historicoRep.save(new HistoricoPedidoModel(idPedido, status, LocalDateTime.now()));
    }

    @Override
    @Transactional
    public void registraPagamento(long idPedido, LocalDateTime dataHora) {
        PedidoModel model = pedidoRep.findById(idPedido).orElse(null);
        if (model == null) {
            return;
        }
        model.setDataHoraPagamento(dataHora);
        pedidoRep.save(model);
    }

    @Override
    public List<MudancaStatus> recuperaHistorico(long idPedido) {
        return historicoRep.findByPedidoIdOrderById(idPedido).stream()
            .map(h -> h.toMudancaStatus())
            .toList();
    }

    @Override
    public long quantidadePedidosPagos(String cpfCliente, LocalDateTime desde) {
        return pedidoRep.countByClienteCpfAndDataHoraPagamentoAfter(cpfCliente, desde);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> recuperaEntreguesEntre(LocalDateTime inicio, LocalDateTime fim) {
        return historicoRep
            .findByStatusAndDataHoraBetweenOrderByDataHora(Pedido.Status.ENTREGUE, inicio, fim)
            .stream()
            .map(h -> h.getPedidoId())
            .distinct()
            .map(id -> recuperaPorId(id))
            .toList();
    }
}
