package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ingredientes")
public class IngredienteModel {
    @Id
    private Long id;
    private String descricao;

    protected IngredienteModel() {}

    public Long getId() { return id; }
    public String getDescricao() { return descricao; }

    public Ingrediente toIngrediente() {
        return new Ingrediente(id, descricao);
    }
}
