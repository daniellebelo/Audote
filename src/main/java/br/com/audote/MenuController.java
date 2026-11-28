package br.com.audote;

import br.com.audote.model.FiltroPet;
import br.com.audote.model.FotoService;
import br.com.audote.model.Localidades;
import br.com.audote.model.Pet;
import br.com.audote.model.PetService;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class MenuController {

    @Autowired
    private PetService petService;

    @Autowired
    private FotoService fotoService;

    @GetMapping("/")
    public String index(@ModelAttribute("f") FiltroPet filtro, Model model) {
        // "f" (os filtros escolhidos) já vai para a tela automaticamente
        model.addAttribute("pets", petService.listarPet(filtro));
        model.addAttribute("cidades", petService.listarCidades());
        return "index";
    }

    @GetMapping("/pet")
    public String cadastrarPet(@RequestParam(name = "fotoGrande", defaultValue = "false") boolean fotoGrande,
                               Model model) {
        Pet pet = new Pet();
        pet.setEstado("SP");
        if (fotoGrande) {
            model.addAttribute("erro", "A foto deve ter no máximo 5 MB.");
        }
        return formulario(pet, model);
    }

    /** Usado pelo JavaScript do cadastro: devolve as cidades do estado, uma por linha. */
    @GetMapping(value = "/pet/cidades", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String cidadesDoEstado(@RequestParam(name = "estado") String estado) {
        return String.join("\n", Localidades.cidades(estado));
    }

    /** Sem JavaScript, o botão "Carregar cidades" mostra de novo o formulário com as cidades do estado. */
    @PostMapping("/pet/cidades")
    public String carregarCidades(@ModelAttribute Pet pet, BindingResult resultado, Model model) {
        if (!Localidades.cidades(pet.getEstado()).contains(pet.getCidade())) {
            pet.setCidade(null);
        }
        return formulario(pet, model);
    }

    @PostMapping("/pet")
    public String cadastrarPet(@ModelAttribute Pet pet, BindingResult resultado,
                               @RequestParam(name = "arquivo", required = false) MultipartFile arquivo,
                               Model model) throws IOException {
        pet.setFoto(null); // o endereço da foto é definido só pelo sistema

        if (resultado.hasErrors() || pet.getIdadeNumero() == null || pet.getIdadeNumero() < 0) {
            model.addAttribute("erro", "Informe a idade com um número inteiro.");
            return formulario(pet, model);
        }
        if (!Localidades.cidades(pet.getEstado()).contains(pet.getCidade())) {
            pet.setCidade(null);
            model.addAttribute("erro", "Escolha uma cidade do estado selecionado e envie a foto novamente.");
            return formulario(pet, model);
        }
        if (arquivo != null && !arquivo.isEmpty()) {
            try {
                pet.setFoto(fotoService.salvar(arquivo));
            } catch (IllegalArgumentException e) {
                model.addAttribute("erro", e.getMessage());
                return formulario(pet, model);
            }
        }

        petService.inserirPet(pet);
        return "sucesso";
    }

    private String formulario(Pet pet, Model model) {
        model.addAttribute("pet", pet);
        model.addAttribute("estados", Localidades.estados());
        model.addAttribute("cidades", Localidades.cidades(pet.getEstado()));
        return "cadastro";
    }

    /** Destino provisório das funções que ainda não existem. */
    @RequestMapping("/em-breve")
    public String emBreve() {
        return "em-breve";
    }
}
