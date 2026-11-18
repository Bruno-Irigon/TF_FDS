package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.CardapioRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@Service
public class CardapioService {
    private CardapioRepository cardapioRepository;
    // por enquanto o cardapio corrente fica so em memoria, comeca com o 1
    private long idCardapioCorrente;

    @Autowired
    public CardapioService(CardapioRepository cardapioRepository){
        this.cardapioRepository = cardapioRepository;
        this.idCardapioCorrente = 1;
    }

    public boolean defineCardapioCorrente(long id){
        if (!cardapioRepository.existe(id)) {
            return false;
        }
        idCardapioCorrente = id;
        return true;
    }

    public long getIdCardapioCorrente(){
        return idCardapioCorrente;
    }

    public Cardapio recuperaCardapioCorrente(){
        return cardapioRepository.recuperaPorId(idCardapioCorrente);
    }

    // procura o produto dentro do cardapio corrente (null se nao estiver nele)
    public Produto recuperaProdutoCardapioCorrente(long idProduto){
        for (Produto p : recuperaCardapioCorrente().getProdutos()) {
            if (p.getId() == idProduto) {
                return p;
            }
        }
        return null;
    }

    public Cardapio recuperaCardapio(long Id){
        return cardapioRepository.recuperaPorId(Id);
    }

    public List<CabecalhoCardapio> recuperaListaDeCardapios(){
        return cardapioRepository.cardapiosDisponiveis();
    }

    public List<Produto> recuperaSugestoesDoChef(){
        return cardapioRepository.indicacoesDoChef();
    }
}
