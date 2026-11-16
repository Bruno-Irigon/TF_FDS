package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemEstoqueJPA_ItfRep extends JpaRepository<ItemEstoqueModel, Long> {
    ItemEstoqueModel findByIngredienteId(Long idIngrediente);
}
