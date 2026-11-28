package br.com.audote.model;

import java.text.Collator;
import java.text.Normalizer;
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

    public List<Pet> listarPet(FiltroPet filtro) {
        List<Pet> pets = pdao.listarPet();
        pets.removeIf(pet -> !combina(pet, filtro));

        if (filtro.getOrdem().equals("nome")) {
            Collator collator = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
            pets.sort(Comparator.comparing(Pet::getNome, collator));
        } else {
            pets.sort(Comparator.comparingDouble(this::quilometros));
        }
        return pets;
    }

    /** Cidades que têm pet cadastrado, para a lista da busca. */
    public List<String> listarCidades() {
        Collator collator = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
        return pdao.listarPet().stream()
                .map(Pet::getCidade)
                .filter(cidade -> cidade != null && !cidade.isBlank())
                .distinct()
                .sorted(collator)
                .toList();
    }

    private boolean combina(Pet pet, FiltroPet f) {
        if (!f.getEspecie().equals("TODOS") && !f.getEspecie().equals(pet.getEspecie())) {
            return false;
        }
        if (!f.getCidade().isBlank() && !f.getCidade().equalsIgnoreCase(pet.getCidade())) {
            return false;
        }
        if (!f.getPorte().isBlank() && !porteCombina(pet.getPorte(), f.getPorte())) {
            return false;
        }
        if (!f.getIdade().isBlank() && !f.getIdade().equals(faixaDeIdade(pet))) {
            return false;
        }
        if (f.isCastrado() && !pet.isCastrado()) {
            return false;
        }
        if (f.isVacinado() && !pet.isVacinado()) {
            return false;
        }
        // "Para apartamento": tudo, menos porte grande
        if (f.getFiltro().equals("apartamento") && porteCombina(pet.getPorte(), "GRANDE")) {
            return false;
        }
        return true;
    }

    /**
     * O porte é texto livre ("Pequeno", "Pequena • 3kg", "Pequenos"), então compara
     * só o começo da palavra, sem acento e sem diferenciar maiúsculas.
     */
    private boolean porteCombina(String porte, String desejado) {
        String texto = semAcento(porte);
        return switch (desejado) {
            case "PEQUENO" -> texto.startsWith("pequen");
            case "MEDIO" -> texto.startsWith("medi");
            case "GRANDE" -> texto.startsWith("grand");
            default -> false;
        };
    }

    /** Filhote: menos de 1 ano. Adulto: de 1 a 7 anos. Idoso: 8 anos ou mais. */
    private String faixaDeIdade(Pet pet) {
        if (pet.getIdadeNumero() == null) {
            return "";
        }
        int meses = "MESES".equals(pet.getIdadeUnidade()) ? pet.getIdadeNumero() : pet.getIdadeNumero() * 12;
        if (meses < 12) {
            return "FILHOTE";
        }
        return meses < 96 ? "ADULTO" : "IDOSO";
    }

    private String semAcento(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
    }

    /** Converte "2,1 km" em 2.1. Pets sem distância ficam no fim da lista. */
    private double quilometros(Pet pet) {
        if (pet.getDistancia() == null || pet.getDistancia().isBlank()) {
            return Double.MAX_VALUE;
        }
        return Double.parseDouble(pet.getDistancia().replace(" km", "").replace(',', '.'));
    }
}
