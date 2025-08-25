package com.lucasteixeira.cadastro_de_cursos.business.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TurmaParticipanteDTO {
    private int codigo;
    private int codigo_turma;
    private int codigo_funcionario;
}
