package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.EstoqueRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemEstoque;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@Service
public class EstoqueService {
    private EstoqueRepository estoqueRepository;

    @Autowired
    public EstoqueService(EstoqueRepository estoqueRepository){
        this.estoqueRepository = estoqueRepository;
    }

    // o estoque ja esta em porcoes, entao precisa de pelo menos 1 de cada ingrediente da receita
    public boolean produtoDisponivel(Produto produto){
        for (Ingrediente ing : produto.getReceita().getIngredientes()) {
            ItemEstoque item = estoqueRepository.recuperaPorIngrediente(ing.getId());
            if (item == null || item.getQuantidade() < 1) {
                return false;
            }
        }
        return true;
    }
}
