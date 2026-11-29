package com.adocaopets.projeto.Models;

import jakarta.annotation.PostConstruct;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Grava e consulta os pets no PostgreSQL. */
@Repository
public class PetDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    public int inserirPet(Pet pet) {
        String sql = "INSERT INTO pet(nome, especie, descricao, idade_numero, idade_unidade, porte, "
                + "temperamento, estado, cidade, foto, novo, contato_email, contato_telefone) "
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        return jdbc.queryForObject(sql, Integer.class,
                pet.getNome(), pet.getEspecie(), pet.getDescricao(),
                pet.getIdadeNumero(), pet.getIdadeUnidade(), pet.getPorte(),
                pet.getTemperamento(), pet.getEstado(), pet.getCidade(),
                pet.getFoto(), pet.isNovo(), pet.getContatoEmail(), pet.getContatoTelefone());
    }

    /** Devolve null quando o pet não existe. */
    public Pet obterPet(int id) {
        // O BeanPropertyRowMapper liga as colunas aos atributos (selo_cor -> seloCor)
        return jdbc.query("SELECT * FROM pet WHERE id = ?", new BeanPropertyRowMapper<>(Pet.class), id)
                .stream().findFirst().orElse(null);
    }

    public List<Pet> listarPet() {
        return jdbc.query("SELECT * FROM pet ORDER BY id", new BeanPropertyRowMapper<>(Pet.class));
    }

    public void atualizarPet(Pet pet) {
        String sql = "UPDATE pet SET nome = ?, especie = ?, descricao = ?, idade_numero = ?, "
                + "idade_unidade = ?, porte = ?, temperamento = ?, estado = ?, cidade = ?, foto = ?, "
                + "contato_email = ?, contato_telefone = ? "
                + "WHERE id = ?";
        jdbc.update(sql,
                pet.getNome(), pet.getEspecie(), pet.getDescricao(),
                pet.getIdadeNumero(), pet.getIdadeUnidade(), pet.getPorte(),
                pet.getTemperamento(), pet.getEstado(), pet.getCidade(),
                pet.getFoto(), pet.getContatoEmail(), pet.getContatoTelefone(), pet.getId());
    }

    /** O pet fica disponível quando não tem pedido pendente nem adoção aprovada. */
    public void atualizarDisponibilidade(int id) {
        String sql = "UPDATE pet SET disponivel = NOT EXISTS "
                + "(SELECT 1 FROM adocao WHERE id_pet = ? AND status <> 'CANCELADA') WHERE id = ?";
        jdbc.update(sql, id, id);
    }

    public void excluirPet(int id) {
        jdbc.update("DELETE FROM pet WHERE id = ?", id);
    }
}
