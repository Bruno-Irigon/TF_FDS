package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "produtos")
public class ProdutoModel {
    @Id
    private Long id;
    private String descricao;
    private int preco;

    // no banco a ligacao produto -> receita esta na tabela produto_receita
    @ManyToOne
    @JoinTable(name = "produto_receita",
               joinColumns = @JoinColumn(name = "produto_id"),
               inverseJoinColumns = @JoinColumn(name = "receita_id"))
    private ReceitaModel receita;

    protected ProdutoModel() {}

    public Long getId() { return id; }
    public String getDescricao() { return descricao; }
    public int getPreco() { return preco; }
    public ReceitaModel getReceita() { return receita; }

    public Produto toProduto() {
        return new Produto(id, descricao, receita.toReceita(), preco);
    }
}
