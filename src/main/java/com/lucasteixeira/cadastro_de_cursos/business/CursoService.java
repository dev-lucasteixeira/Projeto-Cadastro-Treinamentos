package com.lucasteixeira.cadastro_de_cursos.business;


import com.lucasteixeira.cadastro_de_cursos.business.converter.CursoConverter;
import com.lucasteixeira.cadastro_de_cursos.business.dto.CursoDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.FuncionariosDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmaParticipanteDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmasDTO;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Curso;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Funcionarios;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.TurmaParticipante;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Turmas;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.exceptions.ResourceNotFoundException;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.repository.CursoRepository;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.repository.FuncionariosRepository;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.repository.TurmaParticipanteRepository;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.repository.TurmasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoConverter cursoConverter;
    private final TurmasRepository turmasRepository;
    private final FuncionariosRepository funcionariosRepository;
    private final TurmaParticipanteRepository turmaParticipanteRepository;



    @Transactional
    public CursoDTO salvaCurso(CursoDTO cursoDTO){

        //Converte DTO para entidade
        Curso curso = cursoConverter.paraCurso(cursoDTO);

        //Salva o usuário e pega o ID gerado
        curso = cursoRepository.saveCurso(curso);

        //Salva todos os endereços do usuário
        for (Turmas t : curso.getTurma()) {
            t.setCodigo_curso(curso.getCodigo()); // seta FK
            turmasRepository.saveTurmas(t);
        }

        //Salva todos os telefones do usuário
        for (Funcionarios f : curso.getFuncionarios()) {
            f.setCodigo_curso(curso.getCodigo()); // seta FK
            funcionariosRepository.saveFuncionarios(f);
        }

        //Retorna DTO com tudo salvo
        return cursoConverter.paraCursoDTO(curso);
    }


    public void deletaCursoPorCodigo(int codigo){
        cursoRepository.deleteByCodigo(codigo);
    }

    public void deletaTurmaPorCodigo(int codigo){
        turmasRepository.deleteByCodigo(codigo);
    }

    public void deletaTurmaParticipantePorCodigo(int codigo){
        turmaParticipanteRepository.deleteByCodigo(codigo);
    }

    public CursoDTO atualizaCurso(int codigo, CursoDTO dto) {
        Curso curso = cursoConverter.paraCurso(dto);

        Curso cursoAtualizado = cursoRepository.updateCurso(codigo, curso);

        return cursoConverter.paraCursoDTO(cursoAtualizado);
    }

    public TurmasDTO atualizaTurmas(int codigo_turma, TurmasDTO dto) {
        Turmas turma = cursoConverter.paraTurmas(dto);

        Turmas turmaAtualizada = turmasRepository.updateTurmas(codigo_turma, turma);

        return cursoConverter.paraTurmasDTO(turmaAtualizada);
    }


    public TurmasDTO cadastraTurmas(int codigo, TurmasDTO dto){
        Curso curso = cursoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Codigo não encontrado" + codigo));

        Turmas turmas = cursoConverter.paraTurmas(dto);
        turmas.setCodigo_curso(curso.getCodigo());
        Turmas turmasEntity = turmasRepository.saveTurmas(turmas);

        return cursoConverter.paraTurmasDTO(turmasEntity);
    }

    public TurmaParticipanteDTO cadastraTurmaParticipante(int codigo_turma, TurmaParticipanteDTO dto) {
        // Busca a turma
        Turmas turma = turmasRepository.findByIdTurmas(codigo_turma)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada: " + codigo_turma));

        // Converte DTO para entidade
        TurmaParticipante turmaParticipante = cursoConverter.paraTurmaParticipante(dto);

        // Seta o código da turma e do funcionário
        turmaParticipante.setCodigo_turma(turma.getCodigo());
        turmaParticipante.setCodigo_funcionario(dto.getCodigo_funcionario());

        // Salva no repositório
        TurmaParticipante turmaParticipanteEntity = turmaParticipanteRepository.saveTurmaParticipante(turmaParticipante);

        // Retorna o DTO
        return cursoConverter.paraTurmaParticipanteDTO(turmaParticipanteEntity);
    }


    public List<CursoDTO> listaTodosCursos() {
        List<Curso> cursos = cursoRepository.findAll();

        for (Curso curso : cursos) {
            curso.setTurma(turmasRepository.findByCodigoCurso(curso.getCodigo()));
            curso.setFuncionarios(funcionariosRepository.findByCodigoCurso(curso.getCodigo()));
        }

        return cursos.stream()
                .map(cursoConverter::paraCursoDTO)
                .collect(Collectors.toList());
    }

    public List<TurmasDTO> listaTurmasPorCurso(int codigo_curso) {
        return turmasRepository.findByCodigoCurso(codigo_curso).stream()
                .map(cursoConverter::paraTurmasDTO)
                .collect(Collectors.toList());
    }


    public List<TurmaParticipanteDTO> listaTodosParticipantes() {
        return turmaParticipanteRepository.findAll().stream()
                .map(cursoConverter::paraTurmaParticipanteDTO)
                .collect(Collectors.toList());
    }

}
