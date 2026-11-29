package com.adocaopets.projeto.Models;

import jakarta.annotation.PostConstruct;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdotanteDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    public int inserirAdotante(Adotante a) {
        String sql = "INSERT INTO adotante(nome, cpf, telefone, email) VALUES(?, ?, ?, ?) RETURNING id";
        return jdbc.queryForObject(sql, Integer.class,
                a.getNome(), a.getCpf(), a.getTelefone(), a.getEmail());
    }

    public Adotante obterAdotante(int id) {
        return jdbc.query("SELECT * FROM adotante WHERE id = ?",
                new BeanPropertyRowMapper<>(Adotante.class), id).stream().findFirst().orElse(null);
    }

    public Adotante obterPorCpf(String cpf) {
        return jdbc.query("SELECT * FROM adotante WHERE cpf = ?",
                new BeanPropertyRowMapper<>(Adotante.class), cpf).stream().findFirst().orElse(null);
    }

    public List<Adotante> listarAdotante() {
        return jdbc.query("SELECT * FROM adotante ORDER BY nome", new BeanPropertyRowMapper<>(Adotante.class));
    }

    public void atualizarAdotante(Adotante a) {
        String sql = "UPDATE adotante SET nome = ?, cpf = ?, telefone = ?, email = ? WHERE id = ?";
        jdbc.update(sql, a.getNome(), a.getCpf(), a.getTelefone(), a.getEmail(), a.getId());
    }

    public void excluirAdotante(int id) {
        jdbc.update("DELETE FROM adotante WHERE id = ?", id);
    }
}
