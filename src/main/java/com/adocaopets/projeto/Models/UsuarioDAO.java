package com.adocaopets.projeto.Models;

import jakarta.annotation.PostConstruct;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class UsuarioDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    public int inserirUsuario(Usuario u) {
        String sql = "INSERT INTO usuario(nome, email, telefone, senha) VALUES(?, ?, ?, ?) RETURNING id";
        return jdbc.queryForObject(sql, Integer.class,
                u.getNome(), u.getEmail(), u.getTelefone(), u.getSenha());
    }

    public void tornarAdmin(int id, String senha) {
        jdbc.update("UPDATE usuario SET admin = TRUE, senha = ? WHERE id = ?", senha, id);
    }

    public Usuario obterUsuario(int id) {
        return jdbc.query("SELECT * FROM usuario WHERE id = ?",
                new BeanPropertyRowMapper<>(Usuario.class), id).stream().findFirst().orElse(null);
    }

    public Usuario obterPorEmail(String email) {
        return jdbc.query("SELECT * FROM usuario WHERE email = ?",
                new BeanPropertyRowMapper<>(Usuario.class), email).stream().findFirst().orElse(null);
    }
}
