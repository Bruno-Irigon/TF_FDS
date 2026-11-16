package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cardapios")
public class CardapioModel {
    @Id
    private Long id;
    private String titulo;

    @ManyToMany
    @JoinTable(name = "cardapio_produto",
               joinColumns = @JoinColumn(name = "cardapio_id"),
               inverseJoinColumns = @JoinColumn(name = "produto_id"))
    private List<ProdutoModel> produtos;

    protected CardapioModel() {}

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public List<ProdutoModel> getProdutos() { return produtos; }

    public CabecalhoCardapio toCabecalho() {
        return new CabecalhoCardapio(id, titulo);
    }

    public Cardapio toCardapio() {
        List<Produto> prods = produtos.stream()
            .map(p -> p.toProduto())
            .toList();
        return new Cardapio(toCabecalho(), prods);
    }
}
