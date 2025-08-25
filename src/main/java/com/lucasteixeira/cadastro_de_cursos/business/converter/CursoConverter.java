package com.lucasteixeira.cadastro_de_cursos.business.converter;



import com.lucasteixeira.cadastro_de_cursos.business.dto.CursoDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.FuncionariosDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmaParticipanteDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmasDTO;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Curso;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Funcionarios;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.TurmaParticipante;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Turmas;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component //ela é um compenente a mais na aplicação, mas sem regras de negócios
public class CursoConverter {

    public Curso paraCurso(CursoDTO cursoDTO){
        return Curso.builder()
                .nome(cursoDTO.getNome())
                .descricao(cursoDTO.getDescricao())
                .duracao(cursoDTO.getDuracao())
                .turma(paraListaTurmas(cursoDTO.getTurma()))
                .funcionarios(paraListaFuncionarios(cursoDTO.getFuncionarios()))
                .build();
    }

    public List<Turmas> paraListaTurmas(List<TurmasDTO> turmasDTO){
        if (turmasDTO == null) {
            return new ArrayList<>();
        }
        return turmasDTO.stream()
                .map(this::paraTurmas)
                .collect(Collectors.toList());
    }

    public Turmas paraTurmas(TurmasDTO turmasDTO){
        return Turmas.builder()
                .dataInicio(turmasDTO.getDataInicio())
                .dataFim(turmasDTO.getDataFim())
                .local(turmasDTO.getLocal())
                .build();
    }

    public List<Funcionarios> paraListaFuncionarios(List<FuncionariosDTO> funcionariosDTO){
        if (funcionariosDTO == null) {
            return new ArrayList<>();
        }
        return funcionariosDTO.stream()
                .map(this::paraFuncionarios)
                .collect(Collectors.toList());
    }

    public Funcionarios paraFuncionarios(FuncionariosDTO funcionariosDTO){
        return Funcionarios.builder()
                .nome(funcionariosDTO.getNome())
                .cpf(funcionariosDTO.getCpf())
                .datanascimento(funcionariosDTO.getDatanascimento())
                .cargo(funcionariosDTO.getCargo())
                .admissao(funcionariosDTO.getAdmissao())
                .status(funcionariosDTO.isStatus())
                .build();
    }





    public CursoDTO paraCursoDTO(Curso curso){
        return CursoDTO.builder()
                .nome(curso.getNome())
                .descricao(curso.getDescricao())
                .duracao(curso.getDuracao())
                .turma(paraListaTurmasDTO(curso.getTurma()))
                .funcionarios(paraListaFuncionariosDTO(curso.getFuncionarios()))
                .build();
    }

    public List<TurmasDTO> paraListaTurmasDTO(List<Turmas> turmas) {
        if (turmas == null) {
            return new ArrayList<>();
        }
        return turmas.stream()
                .map(this::paraTurmasDTO)
                .collect(Collectors.toList());
    }

    public TurmasDTO paraTurmasDTO(Turmas turmas){
        return TurmasDTO.builder()
                .codigo(turmas.getCodigo())
                .dataInicio(turmas.getDataInicio())
                .dataFim(turmas.getDataFim())
                .local(turmas.getLocal())
                .build();
    }

    public List<FuncionariosDTO> paraListaFuncionariosDTO(List<Funcionarios> funcionarios) {
        if (funcionarios == null) {
            return new ArrayList<>();
        }
        return funcionarios.stream()
                .map(this::paraFuncionariosDTO)
                .collect(Collectors.toList());
    }

    public FuncionariosDTO paraFuncionariosDTO(Funcionarios funcionarios){
        return FuncionariosDTO.builder()
                .nome(funcionarios.getNome())
                .cpf(funcionarios.getCpf())
                .datanascimento(funcionarios.getDatanascimento())
                .cargo(funcionarios.getCargo())
                .admissao(funcionarios.getAdmissao())
                .status(funcionarios.isStatus())
                .build();
    }



    public TurmaParticipante paraTurmaParticipante(TurmaParticipanteDTO dto){
        if(dto == null) return null;
        TurmaParticipante entity = new TurmaParticipante();
        entity.setCodigo(dto.getCodigo());
        entity.setCodigo_turma(dto.getCodigo_turma());
        entity.setCodigo_funcionario(dto.getCodigo_funcionario());
        return entity;
    }


    public TurmaParticipanteDTO paraTurmaParticipanteDTO(TurmaParticipante entity){
        if(entity == null) return null;
        TurmaParticipanteDTO dto = new TurmaParticipanteDTO();
        dto.setCodigo(entity.getCodigo());
        dto.setCodigo_turma(entity.getCodigo_turma());
        dto.setCodigo_funcionario(entity.getCodigo_funcionario());
        return dto;
    }

}
