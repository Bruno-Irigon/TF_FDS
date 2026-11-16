package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ReceitaJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ReceitaModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ReceitasRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;

@Repository
public class ReceitasRepositoryJPA implements ReceitasRepository {
    private ReceitaJPA_ItfRep receitaRep;

    @Autowired
    public ReceitasRepositoryJPA(ReceitaJPA_ItfRep receitaRep) {
        this.receitaRep = receitaRep;
    }

    @Override
    @Transactional(readOnly = true)
    public Receita recuperaReceita(long id) {
        ReceitaModel receita = receitaRep.findById(id).orElse(null);
        if (receita == null) {
            return null;
        }
        return receita.toReceita();
    }
}
