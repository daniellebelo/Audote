package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.FotoService;
import com.adocaopets.projeto.Models.Localidades;
import com.adocaopets.projeto.Models.Pet;
import com.adocaopets.projeto.Models.PetService;
import com.adocaopets.projeto.Models.Usuario;
import com.adocaopets.projeto.Models.UsuarioService;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PetController {

    @Autowired
    private PetService petService;

    @Autowired
    private FotoService fotoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/pets")
    public String listar(Model model) {
        model.addAttribute("pets", petService.listarTodos());
        return "pets/lista";
    }

    @GetMapping("/pet/{id}")
    public String detalhar(@PathVariable("id") int id, Model model) {
        model.addAttribute("pet", buscar(id));
        return "pets/detalhe";
    }

    @GetMapping("/pet/{id}/contato")
    public String contato(@PathVariable("id") int id, Model model) {
        model.addAttribute("pet", buscar(id));
        return "pets/contato";
    }

    @GetMapping("/pet")
    public String novo(@RequestParam(name = "fotoGrande", defaultValue = "false") boolean fotoGrande,
                       @SessionAttribute(name = "usuarioId") Integer idUsuario,
                       Model model) {
        Pet pet = new Pet();
        pet.setEstado("SP");
        Usuario usuario = usuarioService.obterUsuario(idUsuario);
        pet.setContatoEmail(usuario.getEmail());
        pet.setContatoTelefone(usuario.getTelefone());
        if (fotoGrande) {
            model.addAttribute("erro", "A foto deve ter no máximo 5 MB.");
        }
        return formulario(pet, model);
    }

    @GetMapping("/pet/{id}/editar")
    public String editar(@PathVariable("id") int id,
                         @RequestParam(name = "fotoGrande", defaultValue = "false") boolean fotoGrande,
                         Model model) {
        if (fotoGrande) {
            model.addAttribute("erro", "A foto deve ter no máximo 5 MB.");
        }
        return formulario(buscar(id), model);
    }

    /** Botão "Carregar cidades": mostra de novo o formulário com as cidades do estado. */
    @PostMapping("/pet/cidades")
    public String carregarCidades(@ModelAttribute Pet pet, BindingResult resultado, Model model) {
        if (!Localidades.cidades(pet.getEstado()).contains(pet.getCidade())) {
            pet.setCidade(null);
        }
        return formulario(pet, model);
    }

    @PostMapping("/pet")
    public String cadastrar(@ModelAttribute Pet pet, BindingResult resultado,
                            @RequestParam(name = "arquivo", required = false) MultipartFile arquivo,
                            Model model, RedirectAttributes redirect) throws IOException {
        pet.setId(0);
        pet.setFoto(null); // o endereço da foto é definido só pelo sistema
        try {
            conferirBinding(resultado);
            petService.validar(pet);
            pet.setFoto(salvarFoto(arquivo, null));
            int id = petService.inserirPet(pet);
            redirect.addFlashAttribute("mensagem", "Pet cadastrado!");
            return "redirect:/pet/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return formulario(pet, model);
        }
    }

    @PostMapping("/pet/{id}/editar")
    public String atualizar(@PathVariable("id") int id, @ModelAttribute Pet pet, BindingResult resultado,
                            @RequestParam(name = "arquivo", required = false) MultipartFile arquivo,
                            Model model, RedirectAttributes redirect) throws IOException {
        Pet atual = buscar(id);
        pet.setId(id);
        pet.setFoto(atual.getFoto());
        try {
            conferirBinding(resultado);
            petService.validar(pet);
            pet.setFoto(salvarFoto(arquivo, atual.getFoto()));
            petService.atualizarPet(pet);
            redirect.addFlashAttribute("mensagem", "Dados atualizados.");
            return "redirect:/pet/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return formulario(pet, model);
        }
    }

    @PostMapping("/pet/{id}/excluir")
    public String excluir(@PathVariable("id") int id, RedirectAttributes redirect) {
        petService.excluirPet(id);
        redirect.addFlashAttribute("mensagem", "Pet excluído.");
        return "redirect:/pets";
    }

    private Pet buscar(int id) {
        Pet pet = petService.obterPet(id);
        if (pet == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet não encontrado");
        }
        return pet;
    }

    private void conferirBinding(BindingResult resultado) {
        if (resultado.hasErrors()) {
            throw new IllegalArgumentException("Informe a idade com um número inteiro.");
        }
    }

    private String salvarFoto(MultipartFile arquivo, String fotoAtual) throws IOException {
        if (arquivo == null || arquivo.isEmpty()) {
            return fotoAtual;
        }
        return fotoService.salvar(arquivo);
    }

    private String formulario(Pet pet, Model model) {
        model.addAttribute("pet", pet);
        model.addAttribute("estados", Localidades.estados());
        model.addAttribute("cidades", Localidades.cidades(pet.getEstado()));
        return "pets/form";
    }
}
