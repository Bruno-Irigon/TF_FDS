package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemEstoque;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "itens_estoque")
public class ItemEstoqueModel {
    @Id
    private Long id;
    private int quantidade;

    @ManyToOne
    @JoinColumn(name = "ingrediente_id")
    private IngredienteModel ingrediente;

    protected ItemEstoqueModel() {}

    public Long getId() { return id; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public IngredienteModel getIngrediente() { return ingrediente; }

    public ItemEstoque toItemEstoque() {
        return new ItemEstoque(ingrediente.toIngrediente(), quantidade);
    }
}
