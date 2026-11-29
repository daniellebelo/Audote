package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.Adotante;
import com.adocaopets.projeto.Models.AdocaoService;
import com.adocaopets.projeto.Models.AdotanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdotanteController {

    @Autowired
    private AdotanteService adotanteService;

    @Autowired
    private AdocaoService adocaoService;

    @GetMapping("/adotantes")
    public String listar(Model model) {
        model.addAttribute("adotantes", adotanteService.listarAdotante());
        return "adotantes/lista";
    }

    @GetMapping("/adotante/{id}")
    public String detalhar(@PathVariable("id") int id, Model model) {
        model.addAttribute("adotante", buscar(id));
        model.addAttribute("adocoes", adocaoService.listarPorAdotante(id));
        return "adotantes/detalhe";
    }

    @GetMapping("/adotante")
    public String novo(Model model) {
        model.addAttribute("adotante", new Adotante());
        return "adotantes/form";
    }

    @PostMapping("/adotante")
    public String cadastrar(@ModelAttribute Adotante adotante, Model model, RedirectAttributes redirect) {
        adotante.setId(0);
        try {
            adotanteService.inserirAdotante(adotante);
            redirect.addFlashAttribute("mensagem", "Adotante cadastrado.");
            return "redirect:/adotantes";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return "adotantes/form";
        }
    }

    @GetMapping("/adotante/{id}/editar")
    public String editar(@PathVariable("id") int id, Model model) {
        model.addAttribute("adotante", buscar(id));
        return "adotantes/form";
    }

    @PostMapping("/adotante/{id}/editar")
    public String atualizar(@PathVariable("id") int id, @ModelAttribute Adotante adotante,
                            Model model, RedirectAttributes redirect) {
        buscar(id);
        adotante.setId(id);
        try {
            adotanteService.atualizarAdotante(adotante);
            redirect.addFlashAttribute("mensagem", "Dados atualizados.");
            return "redirect:/adotante/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return "adotantes/form";
        }
    }

    @PostMapping("/adotante/{id}/excluir")
    public String excluir(@PathVariable("id") int id, RedirectAttributes redirect) {
        adotanteService.excluirAdotante(id);
        redirect.addFlashAttribute("mensagem", "Adotante excluído.");
        return "redirect:/adotantes";
    }

    private Adotante buscar(int id) {
        Adotante adotante = adotanteService.obterAdotante(id);
        if (adotante == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Adotante não encontrado");
        }
        return adotante;
    }
}
