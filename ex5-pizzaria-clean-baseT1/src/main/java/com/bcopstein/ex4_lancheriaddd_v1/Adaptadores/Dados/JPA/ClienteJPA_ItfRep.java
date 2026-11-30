package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteJPA_ItfRep extends JpaRepository<ClienteModel, String> {
    boolean existsByEmail(String email);
    Optional<ClienteModel> findByEmail(String email);
}
