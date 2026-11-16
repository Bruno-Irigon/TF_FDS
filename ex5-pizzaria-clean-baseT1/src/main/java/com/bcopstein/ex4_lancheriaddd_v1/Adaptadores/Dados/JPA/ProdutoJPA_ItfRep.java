package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProdutoJPA_ItfRep extends JpaRepository<ProdutoModel, Long> {
    @Query("select p from CardapioModel c join c.produtos p where c.id = :idCardapio")
    List<ProdutoModel> findByCardapio(@Param("idCardapio") Long idCardapio);
}
