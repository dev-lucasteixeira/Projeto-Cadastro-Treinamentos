package com.lucasteixeira.cadastro_de_cursos.business.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CursoDTO {

    private int codigo;
    private String nome;
    private String descricao;
    private int duracao;
    private List<TurmasDTO> turma;
    private List<FuncionariosDTO> funcionarios;
}
