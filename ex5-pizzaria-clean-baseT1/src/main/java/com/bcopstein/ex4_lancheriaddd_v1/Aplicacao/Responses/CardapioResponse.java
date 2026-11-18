package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

public class CardapioResponse {
    private Cardapio cardapio;
    private List<Produto> sugestoesDoChef;
    private Set<Long> indisponiveis;
    
    public CardapioResponse(Cardapio cardapio, List<Produto> sugestoesDoChef) {
        this(cardapio, sugestoesDoChef, new HashSet<>());
    }

    public CardapioResponse(Cardapio cardapio, List<Produto> sugestoesDoChef, Set<Long> indisponiveis) {
        this.cardapio = cardapio;
        this.sugestoesDoChef = sugestoesDoChef;
        this.indisponiveis = indisponiveis;
    }

    // ids dos produtos que nao podem ser feitos por falta de ingrediente
    public Set<Long> getIndisponiveis() {
        return indisponiveis;
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    public List<Produto> getSugestoesDoChef() {
        return sugestoesDoChef;
    }
}
