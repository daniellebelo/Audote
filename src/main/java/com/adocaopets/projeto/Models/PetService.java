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

    public int inserirPet(Pet pet) {
        validar(pet);
        pet.setNovo(true);
        if (pet.getFoto() == null || pet.getFoto().isBlank()) {
            pet.setFoto("/img/sem-foto.svg");
        }
        return pdao.inserirPet(pet);
    }

    public Pet obterPet(int id) {
        return pdao.obterPet(id);
    }

    public List<Pet> listarTodos() {
        return pdao.listarPet();
    }

    /** Pets da página inicial: só os disponíveis, filtrados e ordenados. Filtro vazio não restringe. */
    public List<Pet> listarDisponiveis(String especie, String cidade, String porte, String idade, String ordem) {
        List<Pet> pets = pdao.listarPet();
        pets.removeIf(pet -> !pet.isDisponivel());

        if (!especie.equals("TODOS")) {
            pets.removeIf(pet -> !especie.equals(pet.getEspecie()));
        }
        if (!cidade.isEmpty()) {
            pets.removeIf(pet -> !cidade.equals(pet.getLocal()));
        }
        if (!porte.isEmpty()) {
            pets.removeIf(pet -> !porte.equals(categoriaPorte(pet)));
        }
        if (!idade.isEmpty()) {
            pets.removeIf(pet -> !idade.equals(faixaEtaria(pet)));
        }

        if (ordem.equals("nome")) {
            Collator collator = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
            pets.sort(Comparator.comparing(Pet::getNome, collator));
        } else {
            pets.sort(Comparator.comparingInt(Pet::getId).reversed());
        }
        return pets;
    }

    /** Cidades que têm algum pet disponível, para a busca da página inicial. */
    public List<String> listarCidades() {
        return pdao.listarPet().stream()
                .filter(Pet::isDisponivel)
                .map(Pet::getLocal)
                .distinct()
                .sorted(Collator.getInstance(Locale.forLanguageTag("pt-BR")))
                .toList();
    }

    public void atualizarPet(Pet pet) {
        validar(pet);
        pdao.atualizarPet(pet);
    }

    public void excluirPet(int id) {
        pdao.excluirPet(id);
    }

    public void validar(Pet pet) {
        if (vazio(pet.getNome())) {
            throw new IllegalArgumentException("Informe o nome do pet.");
        }
        if (!"CAO".equals(pet.getEspecie()) && !"GATO".equals(pet.getEspecie())) {
            throw new IllegalArgumentException("Selecione a espécie.");
        }
        if (vazio(pet.getDescricao()) || vazio(pet.getPorte())) {
            throw new IllegalArgumentException("Preencha a descrição e o porte.");
        }
        if (pet.getIdadeNumero() == null || pet.getIdadeNumero() < 0
                || (!"ANOS".equals(pet.getIdadeUnidade()) && !"MESES".equals(pet.getIdadeUnidade()))) {
            throw new IllegalArgumentException("Informe a idade em anos ou meses.");
        }
        if (!Localidades.cidades(pet.getEstado()).contains(pet.getCidade())) {
            throw new IllegalArgumentException("Escolha uma cidade do estado selecionado.");
        }
        Contato.validar(pet.getContatoEmail(), pet.getContatoTelefone());
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    /** PEQUENO, MEDIO ou GRANDE. Aceita textos como "Pequena • 3kg". */
    private String categoriaPorte(Pet pet) {
        String porte = pet.getPorte().toLowerCase(Locale.ROOT);
        if (porte.startsWith("pequen")) {
            return "PEQUENO";
        }
        return porte.startsWith("grand") ? "GRANDE" : "MEDIO";
    }

    /** FILHOTE (menos de 1 ano), ADULTO (1 a 7 anos) ou IDOSO (8 anos ou mais). */
    private String faixaEtaria(Pet pet) {
        int meses = "MESES".equals(pet.getIdadeUnidade()) ? pet.getIdadeNumero() : pet.getIdadeNumero() * 12;
        if (meses < 12) {
            return "FILHOTE";
        }
        return meses < 96 ? "ADULTO" : "IDOSO";
    }
}
