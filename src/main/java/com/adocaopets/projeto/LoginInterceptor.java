package com.adocaopets.projeto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.springframework.web.servlet.HandlerInterceptor;

/** Roda antes de cada requisição: sem login, as páginas restritas levam à tela de entrada. */
public class LoginInterceptor implements HandlerInterceptor {

    /** Página inicial, dúvidas, entrada, cadastro, detalhes do pet e arquivos do site. */
    private static final String PUBLICAS =
            "/|/duvidas|/login|/cadastro|/error|/favicon.ico|/pet/[0-9]+|/(css|img|fonts|uploads)/.*";

    public static boolean ehPublica(String rota) {
        return rota.matches(PUBLICAS);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String rota = request.getRequestURI();
        HttpSession session = request.getSession();
        if (ehPublica(rota) || session.getAttribute("usuarioId") != null) {
            return true;
        }
        // Guarda a página pedida para voltar a ela depois do login
        if ("GET".equals(request.getMethod()) && !rota.startsWith("//")) {
            session.setAttribute("destino", rota);
        } else {
            session.removeAttribute("destino");
        }
        response.sendRedirect("/login");
        return false;
    }
}
