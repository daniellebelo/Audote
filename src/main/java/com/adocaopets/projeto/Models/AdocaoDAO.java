package com.adocaopets.projeto.Models;

import jakarta.annotation.PostConstruct;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdocaoDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    private static final String CONSULTA = "SELECT a.*, p.nome AS nome_pet, d.nome AS nome_adotante "
            + "FROM adocao a "
            + "JOIN pet p ON p.id = a.id_pet "
            + "JOIN adotante d ON d.id = a.id_adotante ";

    public void inserirAdocao(Adocao a) {
        String sql = "INSERT INTO adocao(id_pet, id_adotante, status, data) VALUES(?, ?, ?, ?)";
        jdbc.update(sql, a.getIdPet(), a.getIdAdotante(), a.getStatus().name(), a.getData());
    }

    public Adocao obterAdocao(int id) {
        return jdbc.query(CONSULTA + "WHERE a.id = ?", new BeanPropertyRowMapper<>(Adocao.class), id)
                .stream().findFirst().orElse(null);
    }

    public List<Adocao> listarAdocao() {
        return jdbc.query(CONSULTA + "ORDER BY a.data DESC, a.id DESC",
                new BeanPropertyRowMapper<>(Adocao.class));
    }

    public List<Adocao> listarPorAdotante(int idAdotante) {
        return jdbc.query(CONSULTA + "WHERE a.id_adotante = ? ORDER BY a.data DESC, a.id DESC",
                new BeanPropertyRowMapper<>(Adocao.class), idAdotante);
    }

    /** Verifica se o pet tem outro pedido pendente ou adoção aprovada. */
    public boolean existeOutraAtiva(int idPet, int idAdocao) {
        String sql = "SELECT COUNT(*) FROM adocao WHERE id_pet = ? AND id <> ? AND status <> 'CANCELADA'";
        return jdbc.queryForObject(sql, Integer.class, idPet, idAdocao) > 0;
    }

    public void atualizarStatus(int id, StatusAdocao status) {
        jdbc.update("UPDATE adocao SET status = ? WHERE id = ?", status.name(), id);
    }

    public void excluirAdocao(int id) {
        jdbc.update("DELETE FROM adocao WHERE id = ?", id);
    }
}
