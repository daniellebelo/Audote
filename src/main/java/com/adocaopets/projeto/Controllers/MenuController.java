package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.FavoritoService;
import com.adocaopets.projeto.Models.Pet;
import com.adocaopets.projeto.Models.PetService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

/** Página inicial e páginas gerais. */
@Controller
public class MenuController {

    @Autowired
    private PetService petService;

    @Autowired
    private FavoritoService favoritoService;

    @GetMapping("/")
    public String index(@RequestParam(name = "especie", defaultValue = "TODOS") String especie,
                        @RequestParam(name = "cidade", defaultValue = "") String cidade,
                        @RequestParam(name = "porte", defaultValue = "") String porte,
                        @RequestParam(name = "idade", defaultValue = "") String idade,
                        @RequestParam(name = "ordem", defaultValue = "recentes") String ordem,
                        @SessionAttribute(name = "usuarioId", required = false) Integer idUsuario,
                        Model model) {
        List<Pet> pets = petService.listarDisponiveis(especie, cidade, porte, idade, ordem);
        favoritoService.marcar(pets, idUsuario);
        model.addAttribute("pets", pets);
        model.addAttribute("cidades", petService.listarCidades());
        model.addAttribute("especie", especie);
        model.addAttribute("cidade", cidade);
        model.addAttribute("porte", porte);
        model.addAttribute("idade", idade);
        model.addAttribute("ordem", ordem);
        return "index";
    }

    @GetMapping("/duvidas")
    public String duvidas() {
        return "duvidas";
    }
}
