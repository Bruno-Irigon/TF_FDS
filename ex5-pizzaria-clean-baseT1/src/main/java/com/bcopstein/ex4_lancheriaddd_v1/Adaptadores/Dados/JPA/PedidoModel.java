package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class PedidoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_cpf")
    private ClienteModel cliente;

    @Enumerated(EnumType.STRING)
    private Pedido.Status status;

    private LocalDateTime dataHoraPagamento;
    private double valor;
    private double impostos;
    private double desconto;
    private double valorCobrado;

    // salvar o pedido ja salva os itens junto
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedidoModel> itens = new ArrayList<>();

    protected PedidoModel() {}

    public PedidoModel(ClienteModel cliente, Pedido.Status status, double valor, double impostos,
                       double desconto, double valorCobrado) {
        this.cliente = cliente;
        this.status = status;
        this.valor = valor;
        this.impostos = impostos;
        this.desconto = desconto;
        this.valorCobrado = valorCobrado;
    }

    public Long getId() { return id; }

    public void adicionaItem(ProdutoModel produto, int quantidade) {
        itens.add(new ItemPedidoModel(this, produto, quantidade));
    }

    public void setStatus(Pedido.Status status) { this.status = status; }
    public void setDataHoraPagamento(LocalDateTime dataHora) { this.dataHoraPagamento = dataHora; }

    public Pedido toPedido() {
        List<ItemPedido> itensPedido = new ArrayList<>();
        for (ItemPedidoModel item : itens) {
            itensPedido.add(item.toItemPedido());
        }
        return new Pedido(id, cliente.toCliente(), dataHoraPagamento, itensPedido, status,
                          valor, impostos, desconto, valorCobrado);
    }
}
