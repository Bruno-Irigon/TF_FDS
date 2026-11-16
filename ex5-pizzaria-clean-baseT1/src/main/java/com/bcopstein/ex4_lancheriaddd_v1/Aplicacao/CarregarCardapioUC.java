package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CardapioService;

@Component
public class CarregarCardapioUC {
    private CardapioService cardapioService;

    @Autowired
    public CarregarCardapioUC(CardapioService cardapioService){
        this.cardapioService = cardapioService;
    }

    public CardapioResponse run(){
        Cardapio cardapio = cardapioService.recuperaCardapioCorrente();
        List<Produto> sugestoes = cardapioService.recuperaSugestoesDoChef();
        // TODO: marcar os itens indisponiveis (sem ingrediente no estoque)
        //       usar o EstoqueService.produtoDisponivel
        return new CardapioResponse(cardapio, sugestoes);
    }
}
