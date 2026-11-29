package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.FavoritoService;
import com.adocaopets.projeto.Models.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    @Autowired
    private PetService petService;

    @GetMapping("/favoritos")
    public String listar(@SessionAttribute(name = "usuarioId") Integer idUsuario, Model model) {
        model.addAttribute("pets", favoritoService.listarFavoritos(idUsuario));
        model.addAttribute("origem", "favoritos");
        return "favoritos";
    }

    /** Marca ou desmarca o coração e volta para a mesma tela, mantendo os filtros. */
    @PostMapping("/pet/{id}/favorito")
    public String favoritar(@PathVariable("id") int id,
                            @SessionAttribute(name = "usuarioId") Integer idUsuario,
                            @RequestParam(name = "origem", defaultValue = "") String origem,
                            @RequestParam(name = "especie", defaultValue = "TODOS") String especie,
                            @RequestParam(name = "estado", defaultValue = "") String estado,
                            @RequestParam(name = "cidade", defaultValue = "") String cidade,
                            @RequestParam(name = "porte", defaultValue = "") String porte,
                            @RequestParam(name = "idade", defaultValue = "") String idade,
                            @RequestParam(name = "ordem", defaultValue = "recentes") String ordem,
                            RedirectAttributes redirect) {
        if (petService.obterPet(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet não encontrado");
        }
        favoritoService.alternar(idUsuario, id);
        if (origem.equals("favoritos")) {
            return "redirect:/favoritos";
        }
        redirect.addAttribute("especie", especie);
        redirect.addAttribute("estado", estado);
        redirect.addAttribute("cidade", cidade);
        redirect.addAttribute("porte", porte);
        redirect.addAttribute("idade", idade);
        redirect.addAttribute("ordem", ordem);
        return "redirect:/#pet-" + id;
    }
}
