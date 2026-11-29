package com.adocaopets.projeto.Models;

import java.text.Collator;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/** O controller chama o Service, e o Service chama o DAO. */
@Service
public class PetService {

    @Autowired
    PetDAO pdao;

    public void inserirPet(Pet pet) {
        // O formulário não envia estes dados
        pet.setNovo(true);
        if (pet.getFoto() == null || pet.getFoto().isBlank()) {
            pet.setFoto("/img/sem-foto.svg");
        }
        pdao.inserirPet(pet);
    }

    public List<Pet> listarPet(String especie, String ordem) {
        List<Pet> pets = pdao.listarPet();

        if (!especie.equals("TODOS")) {
            pets.removeIf(pet -> !especie.equals(pet.getEspecie()));
        }

        if (ordem.equals("nome")) {
            Collator collator = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
            pets.sort(Comparator.comparing(Pet::getNome, collator));
        } else {
            pets.sort(Comparator.comparingDouble(this::quilometros));
        }
        return pets;
    }

    /** Converte "2,1 km" em 2.1. Pets sem distância ficam no fim da lista. */
    private double quilometros(Pet pet) {
        if (pet.getDistancia() == null || pet.getDistancia().isBlank()) {
            return Double.MAX_VALUE;
        }
        return Double.parseDouble(pet.getDistancia().replace(" km", "").replace(',', '.'));
    }
}
