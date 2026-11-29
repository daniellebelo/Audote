package com.adocaopets.projeto;

import com.adocaopets.projeto.Models.Usuario;
import com.adocaopets.projeto.Models.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttribute;

/** Entrega a todas as telas o usuário logado, usado no cabeçalho. */
@ControllerAdvice
public class UsuarioAdvice {

    @Autowired
    private UsuarioService usuarioService;

    @ModelAttribute("logado")
    public Usuario logado(@SessionAttribute(name = "usuarioId", required = false) Integer id) {
        return id == null ? null : usuarioService.obterUsuario(id);
    }
}
