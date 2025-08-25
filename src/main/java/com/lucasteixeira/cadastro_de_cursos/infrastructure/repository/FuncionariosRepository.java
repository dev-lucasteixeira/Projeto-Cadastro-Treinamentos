package com.lucasteixeira.cadastro_de_cursos.infrastructure.repository;




import com.lucasteixeira.cadastro_de_cursos.infrastructure.entity.Funcionarios;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class FuncionariosRepository {

    private final JdbcTemplate jdbcTemplate;

    public FuncionariosRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Funcionarios> rowMapper = (rs, rowNum) -> {
        Funcionarios funcionarios = new Funcionarios();
        funcionarios.setCodigo(rs.getInt("codigo"));
        funcionarios.setNome(rs.getString("nome"));
        funcionarios.setCpf(rs.getString("cpf"));
        funcionarios.setDatanascimento(rs.getDate("datanascimento").toLocalDate());
        funcionarios.setCargo(rs.getString("cargo"));
        funcionarios.setAdmissao(rs.getDate("admissao").toLocalDate());
        funcionarios.setStatus(rs.getInt("status") == 1);
        funcionarios.setCodigo_curso(rs.getInt("codigo_curso"));
        return funcionarios;
    };


    public Funcionarios saveFuncionarios(Funcionarios funcionarios) {
        String sql = "INSERT INTO funcionarios (nome, cpf, datanascimento, cargo, admissao, status, codigo_curso) " +
                "VALUES (?, ?, ?, ?, ?, ?::bit, ?) RETURNING codigo";

        Integer codigo = jdbcTemplate.queryForObject(sql, new Object[]{
                funcionarios.getNome(),
                funcionarios.getCpf(),
                funcionarios.getDatanascimento(),
                funcionarios.getCargo(),
                funcionarios.getAdmissao(),
                funcionarios.isStatus() ? 1 : 0,
                funcionarios.getCodigo_curso()
        }, Integer.class);

        funcionarios.setCodigo(codigo);
        return funcionarios;
    }


    public List<Funcionarios> findByCodigoCurso(int codigoCurso) {
        String sql = "SELECT * FROM funcionarios WHERE codigo_curso = ?";
        return jdbcTemplate.query(sql, rowMapper, codigoCurso);
    }




}
