package com.adocaopets.projeto.Controllers;

import com.adocaopets.projeto.Models.Usuario;
import com.adocaopets.projeto.Models.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** Entrar, criar conta e sair. */
@Controller
public class ContaController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String login() {
        return "conta/login";
    }

    @PostMapping("/login")
    public String entrar(@RequestParam(name = "email") String email,
                         @RequestParam(name = "senha") String senha,
                         HttpServletRequest request, Model model) {
        Usuario usuario = usuarioService.autenticar(email, senha);
        if (usuario == null) {
            model.addAttribute("erro", "E-mail ou senha incorretos.");
            model.addAttribute("email", email);
            return "conta/login";
        }
        return abrirSessao(usuario.getId(), usuario.isAdmin(), request);
    }

    @GetMapping("/cadastro")
    public String novaConta(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "conta/cadastro";
    }

    @PostMapping("/cadastro")
    public String criarConta(@ModelAttribute Usuario usuario,
                             @RequestParam(name = "novaSenha") String senha,
                             @RequestParam(name = "confirmacao") String confirmacao,
                             HttpServletRequest request, Model model) {
        try {
            int id = usuarioService.cadastrar(usuario, senha, confirmacao);
            return abrirSessao(id, false, request);
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return "conta/cadastro";
        }
    }

    @PostMapping("/sair")
    public String sair(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private String abrirSessao(int idUsuario, boolean admin, HttpServletRequest request) {
        HttpSession session = request.getSession();
        request.changeSessionId(); // troca o identificador da sessão ao entrar
        session.setAttribute("usuarioId", idUsuario);
        session.setAttribute("admin", admin);
        String destino = (String) session.getAttribute("destino");
        session.removeAttribute("destino");
        if (destino == null) {
            // O administrador cai direto nos pedidos de adoção
            destino = admin ? "/adocoes" : "/";
        }
        return "redirect:" + destino;
    }
}
