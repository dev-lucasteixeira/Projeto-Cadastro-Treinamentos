package com.lucasteixeira.cadastro_de_cursos.infrastructure.repository;

import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Curso;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Funcionarios;
import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Turmas;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class CursoRepository {

    private final JdbcTemplate jdbcTemplate;


    public CursoRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Curso> rowMapper = (rs, rowNum) -> {
        Curso curso = new Curso();
        curso.setCodigo(rs.getInt("codigo"));
        curso.setNome(rs.getString("nome"));
        curso.setDescricao(rs.getString("descricao"));
        curso.setDuracao(rs.getInt("duracao"));
        return curso;
    };

    public List<Curso> findAll(){
        return jdbcTemplate.query("SELECT * FROM curso", rowMapper);
    }

    public Curso saveCurso(Curso curso) {
        String sql = "INSERT INTO curso (nome, descricao, duracao) VALUES (?, ?, ?) RETURNING codigo";

        Integer codigo = jdbcTemplate.queryForObject(sql, new Object[]{
                curso.getNome(),
                curso.getDescricao(),
                curso.getDuracao()
        },Integer.class);

        curso.setCodigo(codigo);
        return curso;
    }

    public Curso updateCurso(int codigo, Curso curso) {
        String sql = "UPDATE curso SET nome = ?, descricao = ?, duracao = ? WHERE codigo = ?";

        jdbcTemplate.update(sql,
                curso.getNome(),
                curso.getDescricao(),
                curso.getDuracao(),
                codigo);

        curso.setCodigo(codigo);
        return curso;
    }



    @Transactional
    public void deleteByCodigo(int codigo) {
        String sql = "DELETE FROM curso WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }

    public Optional<Curso> findByCodigo(int codigo) {
        String sql = "SELECT * FROM curso WHERE codigo = ?";
        List<Curso> cursos = jdbcTemplate.query(sql, rowMapper, codigo);
        return cursos.isEmpty() ? Optional.empty() : Optional.of(cursos.get(0));
    }
}
