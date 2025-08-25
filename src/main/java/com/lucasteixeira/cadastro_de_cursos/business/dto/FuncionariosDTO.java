package com.lucasteixeira.cadastro_de_cursos.business.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.BitSet;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FuncionariosDTO {

    private int codigo;
    private String nome;
    private String cpf;
    private LocalDate datanascimento;
    private String cargo;
    private LocalDate admissao;
    private boolean status;
    private int codigo_curso;

}
