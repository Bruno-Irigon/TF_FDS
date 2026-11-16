package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ProdutoJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ProdutoModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ProdutosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@Component
public class ProdutosRepositoryJPA implements ProdutosRepository {
    private ProdutoJPA_ItfRep produtoRep;

    @Autowired
    public ProdutosRepositoryJPA(ProdutoJPA_ItfRep produtoRep) {
        this.produtoRep = produtoRep;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produto> recuperaProdutosCardapio(long id) {
        return produtoRep.findByCardapio(id).stream()
            .map(p -> p.toProduto())
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Produto recuperaProdutoPorid(long id) {
        ProdutoModel produto = produtoRep.findById(id).orElse(null);
        if (produto == null) {
            return null;
        }
        return produto.toProduto();
    }
}
