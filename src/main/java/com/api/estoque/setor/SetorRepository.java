package com.api.estoque.setor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SetorRepository  extends JpaRepository<Setor, UUID> {

    boolean existsByNomeIgnoreCase(String name);
}
