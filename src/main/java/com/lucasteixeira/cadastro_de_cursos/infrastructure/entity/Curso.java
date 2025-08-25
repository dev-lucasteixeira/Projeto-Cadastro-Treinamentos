package com.lucasteixeira.cadastro_de_cursos.infrastructure.entity;




import lombok.*;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Curso{
    private int codigo;
    private String nome;
    private String descricao;
    private int duracao;
    private List<Turmas> turma;
    private List<Funcionarios> funcionarios;

}
