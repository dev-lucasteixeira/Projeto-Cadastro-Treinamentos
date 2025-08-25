package com.lucasteixeira.cadastro_de_cursos.infrastructure.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TurmaParticipante {
    private int codigo;
    private int codigo_turma;
    private int codigo_funcionario;
}
