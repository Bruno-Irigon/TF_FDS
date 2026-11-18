package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.CabecalhoCardapioPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.CardapioPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CarregarCardapioUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.DefineCardapioCorrenteUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaListaCardapiosUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperarCardapioUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@RestController
@RequestMapping("/cardapio")
public class CardapioController {
    private RecuperarCardapioUC recuperaCardapioUC;
    private RecuperaListaCardapiosUC recuperaListaCardapioUC;
    private DefineCardapioCorrenteUC defineCardapioCorrenteUC;
    private CarregarCardapioUC carregarCardapioUC;

    public CardapioController(RecuperarCardapioUC recuperaCardapioUC,
                              RecuperaListaCardapiosUC recuperaListaCardapioUC,
                              DefineCardapioCorrenteUC defineCardapioCorrenteUC,
                              CarregarCardapioUC carregarCardapioUC) {
        this.recuperaCardapioUC = recuperaCardapioUC;
        this.recuperaListaCardapioUC = recuperaListaCardapioUC;
        this.defineCardapioCorrenteUC = defineCardapioCorrenteUC;
        this.carregarCardapioUC = carregarCardapioUC;
    }

    @GetMapping("/{id}")
    @CrossOrigin("*")
    public CardapioPresenter recuperaCardapio(@PathVariable(value="id")long id){
        CardapioResponse cardapioResponse = recuperaCardapioUC.run(id);
        return montaPresenter(cardapioResponse);
    }

    // UC1
    @GetMapping("/lista")
    @CrossOrigin("*")
    public List<CabecalhoCardapioPresenter> recuperaListaCardapios(){
         List<CabecalhoCardapioPresenter> lstCardapios =
            recuperaListaCardapioUC.run().cabecalhos().stream()
            .map(cabCar -> new CabecalhoCardapioPresenter(cabCar.id(),cabCar.titulo()))
            .toList();
         return lstCardapios;
    }

    // UC2
    @PostMapping("/corrente/{id}")
    @CrossOrigin("*")
    public ResponseEntity<String> defineCardapioCorrente(@PathVariable(value="id")long id){
        boolean ok = defineCardapioCorrenteUC.run(id);
        if (!ok) {
            return ResponseEntity.badRequest().body("Cardapio " + id + " nao existe");
        }
        return ResponseEntity.ok("Cardapio corrente: " + id);
    }

    // UC5
    @GetMapping("/corrente")
    @CrossOrigin("*")
    public CardapioPresenter carregaCardapio(){
        CardapioResponse cardapioResponse = carregarCardapioUC.run();
        return montaPresenter(cardapioResponse);
    }

    private CardapioPresenter montaPresenter(CardapioResponse cardapioResponse){
        Set<Long> conjIdSugestoes = new HashSet<>(cardapioResponse.getSugestoesDoChef().stream()
            .map(produto->produto.getId())
            .toList());
        CardapioPresenter cardapioPresenter = new CardapioPresenter(cardapioResponse.getCardapio().getCabecalhoCardapio().titulo());
        for(Produto produto:cardapioResponse.getCardapio().getProdutos()){
            boolean sugestao = conjIdSugestoes.contains(produto.getId());
            boolean disponivel = !cardapioResponse.getIndisponiveis().contains(produto.getId());
            cardapioPresenter.insereItem(produto.getId(), produto.getDescricao(), produto.getPreco(), sugestao, disponivel);
        }
        return cardapioPresenter;
    }
}
