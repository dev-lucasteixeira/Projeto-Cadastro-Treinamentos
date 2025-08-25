package com.lucasteixeira.cadastro_de_cursos.infrastructure.entity;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Turmas {

    private int codigo;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String local;
    private int codigo_curso;
}
