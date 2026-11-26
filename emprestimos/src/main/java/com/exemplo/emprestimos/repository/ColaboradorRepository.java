package com.exemplo.emprestimos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.emprestimos.model.Colaborador;

public interface ColaboradorRepository extends JpaRepository<Colaborador, Long> {

    boolean existsByEmail(String email);
}
