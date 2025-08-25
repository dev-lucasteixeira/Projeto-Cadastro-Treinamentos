package com.lucasteixeira.cadastro_de_cursos.infrastructure.repository;




import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Turmas;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class TurmasRepository {

    private final JdbcTemplate jdbcTemplate;

    public TurmasRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Turmas> rowMapper = (rs, rowNum) -> {
        Turmas turmas = new Turmas();
        turmas.setCodigo(rs.getInt("codigo"));
        turmas.setDataInicio(rs.getDate("datainicio").toLocalDate());
        turmas.setDataFim(rs.getDate("datafim").toLocalDate());
        turmas.setLocal(rs.getString("local"));
        turmas.setCodigo_curso(rs.getInt("codigo_curso"));
        return turmas;
    };


    public Turmas saveTurmas(Turmas turmas) {
        String sql = "INSERT INTO turma (datainicio, datafim, local, codigo_curso) " +
                "VALUES (?, ?, ?, ?) RETURNING codigo";

        Integer codigo = jdbcTemplate.queryForObject(sql, new Object[]{
                turmas.getDataInicio(),
                turmas.getDataFim(),
                turmas.getLocal(),
                turmas.getCodigo_curso()
        }, Integer.class);

        turmas.setCodigo(codigo);
        return turmas;
    }

    public Optional<Turmas> findByIdTurmas(int codigo) {
        String sql = "SELECT * FROM turma WHERE codigo = ?";
        List<Turmas> turmas = jdbcTemplate.query(sql, rowMapper, codigo);
        return turmas.isEmpty() ? Optional.empty() : Optional.of(turmas.get(0));
    }

    public List<Turmas> findByCodigoCurso(int codigo_curso) {
        String sql = "SELECT * FROM turma WHERE codigo_curso = ?";
        return jdbcTemplate.query(sql, rowMapper, codigo_curso);
    }

    public Turmas updateTurmas(int codigo, Turmas turma) {
        String sql = "UPDATE turma SET datainicio = ?, datafim = ?, local = ? " +
                "WHERE codigo = ?";

        jdbcTemplate.update(sql,
                turma.getDataInicio(),
                turma.getDataFim(),
                turma.getLocal(),
                codigo);

        turma.setCodigo(codigo);
        return turma;
    }


    @Transactional
    public void deleteByCodigo(int codigo) {
        String sql = "DELETE FROM turma WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }


}


