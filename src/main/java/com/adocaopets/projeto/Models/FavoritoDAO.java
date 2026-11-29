package com.adocaopets.projeto.Models;

import jakarta.annotation.PostConstruct;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Cada linha da tabela liga um usuário a um pet favorito. */
@Repository
public class FavoritoDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    public List<Integer> listarIds(int idUsuario) {
        return jdbc.queryForList("SELECT id_pet FROM favorito WHERE id_usuario = ?", Integer.class, idUsuario);
    }

    public void inserirFavorito(int idUsuario, int idPet) {
        jdbc.update("INSERT INTO favorito(id_usuario, id_pet) VALUES(?, ?) ON CONFLICT DO NOTHING",
                idUsuario, idPet);
    }

    public void excluirFavorito(int idUsuario, int idPet) {
        jdbc.update("DELETE FROM favorito WHERE id_usuario = ? AND id_pet = ?", idUsuario, idPet);
    }
}
