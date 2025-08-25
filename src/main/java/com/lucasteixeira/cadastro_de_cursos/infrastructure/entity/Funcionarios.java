package com.lucasteixeira.cadastro_de_cursos.infrastructure.entity;

import lombok.*;

import java.time.LocalDate;
import java.util.BitSet;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Funcionarios {


    private int codigo;
    private String nome;
    private String cpf;
    private LocalDate datanascimento;
    private String cargo;
    private LocalDate admissao;
    private boolean status;
    private int codigo_curso;
}
