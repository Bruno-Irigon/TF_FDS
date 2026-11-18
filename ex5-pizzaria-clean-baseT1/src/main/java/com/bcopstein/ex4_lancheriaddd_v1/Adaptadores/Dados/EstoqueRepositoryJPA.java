package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ItemEstoqueJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ItemEstoqueModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.EstoqueRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemEstoque;

@Component
public class EstoqueRepositoryJPA implements EstoqueRepository {
    private ItemEstoqueJPA_ItfRep estoqueRep;

    @Autowired
    public EstoqueRepositoryJPA(ItemEstoqueJPA_ItfRep estoqueRep) {
        this.estoqueRep = estoqueRep;
    }

    @Override
    public List<ItemEstoque> recuperaTodos() {
        return estoqueRep.findAll().stream()
            .map(i -> i.toItemEstoque())
            .toList();
    }

    @Override
    public ItemEstoque recuperaPorIngrediente(long idIngrediente) {
        ItemEstoqueModel item = estoqueRep.findByIngredienteId(idIngrediente);
        if (item == null) {
            return null;
        }
        return item.toItemEstoque();
    }

    @Override
    public void atualizaQuantidade(long idIngrediente, int quantidade) {
        ItemEstoqueModel item = estoqueRep.findByIngredienteId(idIngrediente);
        item.setQuantidade(quantidade);
        estoqueRep.save(item);
    }
}
