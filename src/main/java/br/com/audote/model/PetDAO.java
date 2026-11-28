package br.com.audote.model;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * VERSÃO PROVISÓRIA: guarda os pets em memória, só para as telas funcionarem.
 * Os cadastros são perdidos quando o sistema é reiniciado.
 *
 * TODO back-end: trocar a lista por JdbcTemplate, como no ClienteDAO da aula.
 * Para continuar devolvendo objetos Pet, dá para usar
 * new BeanPropertyRowMapper<>(Pet.class), que liga a coluna selo_cor a seloCor.
 */
@Repository
public class PetDAO {

    private final List<Pet> pets = new ArrayList<>();

    public PetDAO() {
        inserirPet(new Pet("Caramelo", "CAO", "Cão • Vira-lata caramelo", "Filhote", "amarelo", false, true,
                "2,1 km", "Dócil", 8, "MESES", "Médio • 12kg", false, true, "SP", "São Paulo",
                "/img/pets/caramelo.jpg"));
        inserirPet(new Pet("Luna", "GATO", "Gata • Siamês mix", "Calma", "azul", true, false,
                "3,4 km", "Dócil", 2, "ANOS", "Pequena • 3kg", true, true, "SP", "São Paulo",
                "/img/pets/luna.jpg"));
        inserirPet(new Pet("Thor", "CAO", "Cão • Porte grande", "Energético", "verde", false, false,
                "5,0 km", "Dócil", 1, "ANOS", "Grande • 28kg", true, true, "SP", "São Paulo",
                "/img/pets/thor.jpg"));
        inserirPet(new Pet("Mia & Tom", "GATO", "Gatos • Frajolinhas", "Dupla", "rosa", false, false,
                "1,2 km", "Dócil", 4, "MESES", "Pequenos", false, true, "SP", "São Paulo",
                "/img/pets/mia-tom.jpg"));
        inserirPet(new Pet("Paçoca", "CAO", "Cadela • Adulta dócil", "Dócil", "lilas", false, false,
                "4,8 km", "Dócil", 6, "ANOS", "Média • 14kg", true, true, "SP", "São Paulo",
                "/img/pets/pacoca.jpg"));
        inserirPet(new Pet("Simba", "GATO", "Gato • Laranja", "Brincalhão", "creme", false, false,
                "6,3 km", "Dócil", 6, "MESES", "Pequeno • 2kg", false, false, "SP", "São Paulo",
                "/img/pets/simba.jpg"));
    }

    public synchronized void inserirPet(Pet pet) {
        pet.setId(pets.size() + 1);
        pets.add(pet);
    }

    public synchronized List<Pet> listarPet() {
        return new ArrayList<>(pets);
    }
}

