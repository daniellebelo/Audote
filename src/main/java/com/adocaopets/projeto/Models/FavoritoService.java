package com.adocaopets.projeto.Models;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FavoritoService {

    @Autowired
    FavoritoDAO fdao;

    @Autowired
    PetDAO pdao;

    /** Marca o coração dos pets favoritos do usuário. Sem login, nenhum fica marcado. */
    public void marcar(List<Pet> pets, Integer idUsuario) {
        List<Integer> ids = idUsuario == null ? List.of() : fdao.listarIds(idUsuario);
        for (Pet pet : pets) {
            pet.setFavorito(ids.contains(pet.getId()));
        }
    }

    public List<Pet> listarFavoritos(int idUsuario) {
        List<Pet> pets = pdao.listarPet();
        marcar(pets, idUsuario);
        pets.removeIf(pet -> !pet.isFavorito());
        return pets;
    }

    public void alternar(int idUsuario, int idPet) {
        if (fdao.listarIds(idUsuario).contains(idPet)) {
            fdao.excluirFavorito(idUsuario, idPet);
        } else {
            fdao.inserirFavorito(idUsuario, idPet);
        }
    }
}
