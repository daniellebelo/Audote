package com.adocaopets.projeto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Set;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

/** Roda antes de cada requisição e confere quem pode abrir a página. */
public class LoginInterceptor implements HandlerInterceptor {

    /** Abertas a todos. "/**" e "/img/pets/**" são os arquivos do site. */
    private static final Set<String> PUBLICAS = Set.of(
            "/", "/duvidas", "/login", "/cadastro", "/pet/{id}", "/error", "/**", "/img/pets/**");

    /** Só o administrador. */
    private static final Set<String> DO_ADMIN = Set.of(
            "/pets", "/pet/{id}/editar", "/pet/{id}/excluir",
            "/adotantes", "/adotante", "/adotante/{id}", "/adotante/{id}/editar", "/adotante/{id}/excluir",
            "/adocoes", "/adocao/{id}/status", "/adocao/{id}/excluir");

    public static boolean ehPublica(String rota) {
        return PUBLICAS.contains(rota);
    }

    public static boolean ehDoAdmin(String rota) {
        return DO_ADMIN.contains(rota);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String rota = String.valueOf(request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE));
        if (ehPublica(rota)) {
            return true;
        }
        HttpSession session = request.getSession();
        if (session.getAttribute("usuarioId") == null) {
            // Guarda a página pedida para voltar a ela depois do login
            String pedida = request.getRequestURI();
            if ("GET".equals(request.getMethod()) && !pedida.startsWith("//")) {
                session.setAttribute("destino", pedida);
            } else {
                session.removeAttribute("destino");
            }
            response.sendRedirect("/login");
            return false;
        }
        if (ehDoAdmin(rota) && !Boolean.TRUE.equals(session.getAttribute("admin"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }
}
