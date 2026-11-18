package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CardapioService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.EstoqueService;

@Component
public class CarregarCardapioUC {
    private CardapioService cardapioService;
    private EstoqueService estoqueService;

    @Autowired
    public CarregarCardapioUC(CardapioService cardapioService, EstoqueService estoqueService){
        this.cardapioService = cardapioService;
        this.estoqueService = estoqueService;
    }

    public CardapioResponse run(){
        Cardapio cardapio = cardapioService.recuperaCardapioCorrente();
        List<Produto> sugestoes = cardapioService.recuperaSugestoesDoChef();
        // marca os itens que estao sem ingrediente no estoque
        Set<Long> indisponiveis = new HashSet<>();
        for (Produto p : cardapio.getProdutos()) {
            if (!estoqueService.produtoDisponivel(p)) {
                indisponiveis.add(p.getId());
            }
        }
        return new CardapioResponse(cardapio, sugestoes, indisponiveis);
    }
}
