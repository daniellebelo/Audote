package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.Adotante;
import com.adocaopets.projeto.Models.AdocaoService;
import com.adocaopets.projeto.Models.Pet;
import com.adocaopets.projeto.Models.PetService;
import com.adocaopets.projeto.Models.StatusAdocao;
import com.adocaopets.projeto.Models.Usuario;
import com.adocaopets.projeto.Models.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdocaoController {

    @Autowired
    private AdocaoService adocaoService;

    @Autowired
    private PetService petService;

    @Autowired
    private UsuarioService usuarioService;

    /** Botão "Quero adotar". */
    @GetMapping("/adotar/{idPet}")
    public String formulario(@PathVariable("idPet") int idPet,
                             @SessionAttribute(name = "usuarioId") Integer idUsuario, Model model) {
        // Começa com os dados da conta; falta só o CPF
        Usuario usuario = usuarioService.obterUsuario(idUsuario);
        Adotante adotante = new Adotante();
        adotante.setNome(usuario.getNome());
        adotante.setEmail(usuario.getEmail());
        adotante.setTelefone(usuario.getTelefone());
        model.addAttribute("pet", buscarPet(idPet));
        model.addAttribute("adotante", adotante);
        return "adocoes/form";
    }

    @PostMapping("/adotar/{idPet}")
    public String solicitar(@PathVariable("idPet") int idPet, @ModelAttribute Adotante adotante,
                            Model model, RedirectAttributes redirect) {
        try {
            adocaoService.solicitarAdocao(idPet, adotante);
            redirect.addFlashAttribute("mensagem", "Pedido de adoção enviado! Ele está pendente de análise.");
            return "redirect:/pet/" + idPet;
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("pet", buscarPet(idPet));
            return "adocoes/form";
        }
    }

    @GetMapping("/adocoes")
    public String listar(Model model) {
        model.addAttribute("adocoes", adocaoService.listarAdocao());
        model.addAttribute("statusList", StatusAdocao.values());
        return "adocoes/lista";
    }

    @PostMapping("/adocao/{id}/status")
    public String atualizarStatus(@PathVariable("id") int id,
                                  @RequestParam("status") StatusAdocao status,
                                  RedirectAttributes redirect) {
        try {
            adocaoService.atualizarStatus(id, status);
            redirect.addFlashAttribute("mensagem", "Status atualizado.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/adocoes";
    }

    @PostMapping("/adocao/{id}/excluir")
    public String excluir(@PathVariable("id") int id, RedirectAttributes redirect) {
        adocaoService.excluirAdocao(id);
        redirect.addFlashAttribute("mensagem", "Pedido excluído.");
        return "redirect:/adocoes";
    }

    private Pet buscarPet(int id) {
        Pet pet = petService.obterPet(id);
        if (pet == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet não encontrado");
        }
        return pet;
    }
}
