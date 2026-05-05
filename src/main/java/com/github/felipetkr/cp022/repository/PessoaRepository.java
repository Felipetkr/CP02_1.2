package com.github.felipetkr.cp022.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.github.felipetkr.cp022.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}