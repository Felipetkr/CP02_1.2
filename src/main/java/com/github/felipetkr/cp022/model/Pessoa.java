package com.github.felipetkr.cp022.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pessoas")
public class Pessoa {

    @Id
    private Long id;

    @Column(name = "nome_pessoa", length = 100, nullable = false)
    private String nome;

    @Column(name = "sobrenome_pessoa", length = 100, nullable = false)
    private String sobrenome;

    @Column(name = "idade", nullable = false)
    private Integer idade;

    @Column(name = "email", length = 100, nullable = false)
    private String email;

    @Column(name = "apelido", length = 50, nullable = true)
    private String apelido;
}
