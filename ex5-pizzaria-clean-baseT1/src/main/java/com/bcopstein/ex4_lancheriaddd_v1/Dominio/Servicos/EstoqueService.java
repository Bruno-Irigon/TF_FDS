package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.EstoqueRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemEstoque;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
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

    // devolve os itens do pedido que nao podem ser atendidos (lista vazia = tem tudo)
    public List<ItemPedido> itensSemEstoque(List<ItemPedido> itens){
        // copia das quantidades pra ir descontando conforme "reserva" cada item
        Map<Long, Integer> disponivel = new HashMap<>();
        for (ItemEstoque ie : estoqueRepository.recuperaTodos()) {
            disponivel.put(ie.getIngrediente().getId(), ie.getQuantidade());
        }
        List<ItemPedido> faltando = new ArrayList<>();
        for (ItemPedido item : itens) {
            List<Ingrediente> ingredientes = item.getItem().getReceita().getIngredientes();
            boolean tem = true;
            for (Ingrediente ing : ingredientes) {
                if (disponivel.getOrDefault(ing.getId(), 0) < item.getQuantidade()) {
                    tem = false;
                }
            }
            if (tem) {
                for (Ingrediente ing : ingredientes) {
                    disponivel.put(ing.getId(), disponivel.get(ing.getId()) - item.getQuantidade());
                }
            } else {
                faltando.add(item);
            }
        }
        return faltando;
    }

    // tira do estoque os ingredientes usados pelos itens do pedido
    public void baixaEstoque(List<ItemPedido> itens){
        alteraEstoque(itens, -1);
    }

    // devolve os ingredientes pro estoque (pedido cancelado)
    public void devolveEstoque(List<ItemPedido> itens){
        alteraEstoque(itens, 1);
    }

    private void alteraEstoque(List<ItemPedido> itens, int sinal){
        for (ItemPedido item : itens) {
            for (Ingrediente ing : item.getItem().getReceita().getIngredientes()) {
                ItemEstoque ie = estoqueRepository.recuperaPorIngrediente(ing.getId());
                int nova = ie.getQuantidade() + sinal * item.getQuantidade();
                estoqueRepository.atualizaQuantidade(ing.getId(), nova);
            }
        }
    }
}
