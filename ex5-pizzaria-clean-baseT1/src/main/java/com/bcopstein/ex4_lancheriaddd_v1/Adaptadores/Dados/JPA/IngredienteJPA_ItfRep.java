package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IngredienteJPA_ItfRep extends JpaRepository<IngredienteModel, Long> {
    @Query("select i from ReceitaModel r join r.ingredientes i where r.id = :idReceita")
    List<IngredienteModel> findByReceita(@Param("idReceita") Long idReceita);
}
