package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CardapioService;

@Component
public class DefineCardapioCorrenteUC {
    private CardapioService cardapioService;

    @Autowired
    public DefineCardapioCorrenteUC(CardapioService cardapioService){
        this.cardapioService = cardapioService;
    }

    public boolean run(long idCardapio){
        return cardapioService.defineCardapioCorrente(idCardapio);
    }
}
