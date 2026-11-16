package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.CardapioJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.CardapioModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.CardapioRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ProdutosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@Component
public class CardapioRepositoryJPA implements CardapioRepository {
    private CardapioJPA_ItfRep cardapioRep;
    private ProdutosRepository produtosRepository;

    @Autowired
    public CardapioRepositoryJPA(CardapioJPA_ItfRep cardapioRep, ProdutosRepository produtosRepository) {
        this.cardapioRep = cardapioRep;
        this.produtosRepository = produtosRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Cardapio recuperaPorId(long id) {
        CardapioModel cardapio = cardapioRep.findById(id).orElse(null);
        if (cardapio == null) {
            return null;
        }
        return cardapio.toCardapio();
    }

    @Override
    // Por enquanto retorna sempre a pizza de queijo e presunto como indicação do "chef"
    public List<Produto> indicacoesDoChef() {
        return List.of(produtosRepository.recuperaProdutoPorid(2L));
    }

    @Override
    public List<CabecalhoCardapio> cardapiosDisponiveis() {
        return cardapioRep.findAll().stream()
            .map(c -> c.toCabecalho())
            .toList();
    }

    @Override
    public boolean existe(long id) {
        return cardapioRep.existsById(id);
    }
}
