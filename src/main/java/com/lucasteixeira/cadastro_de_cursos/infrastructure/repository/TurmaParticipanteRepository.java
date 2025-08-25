package com.lucasteixeira.cadastro_de_cursos.infrastructure.repository;

import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.TurmaParticipante;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class TurmaParticipanteRepository {
    private final JdbcTemplate jdbcTemplate;

    public TurmaParticipanteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<TurmaParticipante> rowMapper = (rs, rowNum) -> {
        TurmaParticipante turmaParticipante = new TurmaParticipante();
        turmaParticipante.setCodigo(rs.getInt("codigo"));
        turmaParticipante.setCodigo_funcionario(rs.getInt("codigo_funcionario"));
        turmaParticipante.setCodigo_turma(rs.getInt("codigo_turma"));
        return turmaParticipante;
    };

    public List<TurmaParticipante> findAll() {
        String sql = "SELECT * FROM turmaparticipante";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public TurmaParticipante saveTurmaParticipante(TurmaParticipante turmaParticipante) {
        String sql = "INSERT INTO turmaparticipante (codigo_turma, codigo_funcionario) " +
                "VALUES (?, ?) RETURNING codigo";

        Integer codigo = jdbcTemplate.queryForObject(sql, new Object[]{
                turmaParticipante.getCodigo_turma(),
                turmaParticipante.getCodigo_funcionario()
        }, Integer.class);

        turmaParticipante.setCodigo(codigo);
        return turmaParticipante;
    }


    @Transactional
    public void deleteByCodigo(int codigo) {
        String sql = "DELETE FROM turmaparticipante WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }

}
