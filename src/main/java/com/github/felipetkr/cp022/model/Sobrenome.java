package com.github.felipetkr.cp022.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "sobrenomes")
public class Sobrenome {

    @Id
    private Long id;

    @Column(name = "nome_sobrenome", length = 100, nullable = false)
    private String sobrenome;

    @Column(name = "origem", length = 100, nullable = false)
    private String origem;

    @Column(name = "nacionalidade", length = 100, nullable = false)
    private String nacionalidade;

    @Column(name = "qtd_letras", nullable = false)
    private Integer quantidadeLetras;

    @Column(name = "significado", length = 100, nullable = true)
    private String significado;
}
