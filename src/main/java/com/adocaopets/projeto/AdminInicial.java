package com.adocaopets.projeto;

import com.adocaopets.projeto.Models.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Roda quando o site inicia e cria o administrador. A senha vem da variável
 * ADMIN_SENHA, para não ficar escrita no código.
 */
@Component
public class AdminInicial implements ApplicationRunner {

    @Autowired
    private UsuarioService usuarioService;

    @Value("${admin.email}")
    private String email;

    @Value("${admin.senha}")
    private String senha;

    @Override
    public void run(ApplicationArguments args) {
        if (senha.length() < 6) {
            System.out.println("Administrador não alterado: defina ADMIN_SENHA com 6 caracteres ou mais.");
            return;
        }
        usuarioService.garantirAdmin(email, senha);
        System.out.println("Administrador pronto: " + email);
    }
}
