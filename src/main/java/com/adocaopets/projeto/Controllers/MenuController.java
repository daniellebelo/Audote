package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.FavoritoService;
import com.adocaopets.projeto.Models.Localidades;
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
                        @RequestParam(name = "estado", defaultValue = "") String estado,
                        @RequestParam(name = "cidade", defaultValue = "") String cidade,
                        @RequestParam(name = "porte", defaultValue = "") String porte,
                        @RequestParam(name = "idade", defaultValue = "") String idade,
                        @RequestParam(name = "ordem", defaultValue = "recentes") String ordem,
                        @SessionAttribute(name = "usuarioId", required = false) Integer idUsuario,
                        Model model) {
        // A lista de cidades envia "SP|Santos": sem estado escolhido, vale o da cidade
        if (cidade.contains("|")) {
            String[] partes = cidade.split("[|]", 2);
            if (estado.isEmpty()) {
                estado = partes[0];
            }
            cidade = estado.equals(partes[0]) ? partes[1] : "";
        }
        // Se o estado mudou, a cidade escolhida antes deixa de valer
        if (!Localidades.cidades(estado).contains(cidade)) {
            cidade = "";
        }
        List<Pet> pets = petService.listarDisponiveis(especie, estado, cidade, porte, idade, ordem);
        favoritoService.marcar(pets, idUsuario);
        model.addAttribute("pets", pets);
        model.addAttribute("estados", Localidades.estados());
        model.addAttribute("cidades", Localidades.cidadesPorEstado(estado));
        model.addAttribute("especie", especie);
        model.addAttribute("estado", estado);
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
