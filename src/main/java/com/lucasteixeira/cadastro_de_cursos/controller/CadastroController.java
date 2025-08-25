package com.lucasteixeira.cadastro_de_cursos.controller;

import com.lucasteixeira.cadastro_de_cursos.business.CursoService;
import com.lucasteixeira.cadastro_de_cursos.business.dto.CursoDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmaParticipanteDTO;
import com.lucasteixeira.cadastro_de_cursos.business.dto.TurmasDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
@RequiredArgsConstructor
public class CadastroController {

    private final CursoService cursoService;

    //Curso
    @PostMapping
    public ResponseEntity<CursoDTO> salvaCurso(@RequestBody CursoDTO cursoDTO) {
        return ResponseEntity.ok(cursoService.salvaCurso(cursoDTO));
    }

    @GetMapping
    public ResponseEntity<List<CursoDTO>> listaCursos() {
        return ResponseEntity.ok(cursoService.listaTodosCursos());
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<CursoDTO> atualizaCurso(@PathVariable int codigo, @RequestBody CursoDTO dto) {
        return ResponseEntity.ok(cursoService.atualizaCurso(codigo, dto));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletaCurso(@PathVariable int codigo) {
        cursoService.deletaCursoPorCodigo(codigo);
        return ResponseEntity.ok().build();
    }

    // Turma
    @PostMapping("/{codigo_curso}/turma")
    public ResponseEntity<TurmasDTO> cadastraTurma(@PathVariable int codigo_curso, @RequestBody TurmasDTO dto) {
        return ResponseEntity.ok(cursoService.cadastraTurmas(codigo_curso, dto));
    }

    @PutMapping("/turma/{codigo}")
    public ResponseEntity<TurmasDTO> atualizaTurma(@PathVariable int codigo, @RequestBody TurmasDTO dto) {
        return ResponseEntity.ok(cursoService.atualizaTurmas(codigo, dto));
    }

    @DeleteMapping("/turma/{codigo_turma}")
    public ResponseEntity<Void> deletaTurma(@PathVariable int codigo_turma) {
        cursoService.deletaTurmaPorCodigo(codigo_turma);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/turma")
    public ResponseEntity<List<TurmasDTO>> listaTurmasPorCurso(@RequestParam("codigo_curso") int codigo_curso) {
        return ResponseEntity.ok(cursoService.listaTurmasPorCurso(codigo_curso));
    }

    // Turma Participantes
    @PostMapping("/turma/{codigo_turma}/participantes")
    public ResponseEntity<TurmaParticipanteDTO> cadastraParticipante(
            @PathVariable int codigo_turma,
            @RequestBody TurmaParticipanteDTO dto) {

        return ResponseEntity.ok(cursoService.cadastraTurmaParticipante(codigo_turma, dto));
    }


    @GetMapping("/participantes")
    public ResponseEntity<List<TurmaParticipanteDTO>> listaParticipantes() {
        return ResponseEntity.ok(cursoService.listaTodosParticipantes());
    }

    @DeleteMapping("/participantes/{codigo}")
    public ResponseEntity<Void> deletaParticipante(@PathVariable int codigo) {
        cursoService.deletaTurmaParticipantePorCodigo(codigo);
        return ResponseEntity.ok().build();
    }
}
