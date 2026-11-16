package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.IngredienteJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.IngredientesRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;

@Repository
public class IngredientesRepositoryJPA implements IngredientesRepository {
    private IngredienteJPA_ItfRep ingredienteRep;

    @Autowired
    public IngredientesRepositoryJPA(IngredienteJPA_ItfRep ingredienteRep) {
        this.ingredienteRep = ingredienteRep;
    }

    @Override
    public List<Ingrediente> recuperaTodos() {
        return ingredienteRep.findAll().stream()
            .map(i -> i.toIngrediente())
            .toList();
    }

    @Override
    public List<Ingrediente> recuperaIngredientesReceita(long id) {
        return ingredienteRep.findByReceita(id).stream()
            .map(i -> i.toIngrediente())
            .toList();
    }
}
