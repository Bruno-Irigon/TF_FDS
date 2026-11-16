package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "receitas")
public class ReceitaModel {
    @Id
    private Long id;
    private String titulo;

    @ManyToMany
    @JoinTable(name = "receita_ingrediente",
               joinColumns = @JoinColumn(name = "receita_id"),
               inverseJoinColumns = @JoinColumn(name = "ingrediente_id"))
    private List<IngredienteModel> ingredientes;

    protected ReceitaModel() {}

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public List<IngredienteModel> getIngredientes() { return ingredientes; }

    public Receita toReceita() {
        List<Ingrediente> ings = ingredientes.stream()
            .map(i -> i.toIngrediente())
            .toList();
        return new Receita(id, titulo, ings);
    }
}
