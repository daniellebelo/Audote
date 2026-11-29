package com.adocaopets.projeto.Models;

import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    UsuarioDAO udao;

    public int cadastrar(Usuario u, String senha, String confirmacao) {
        if (u.getNome() == null || u.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        Contato.validar(u.getEmail(), u.getTelefone());
        if (senha.length() < 6) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 6 caracteres.");
        }
        if (!senha.equals(confirmacao)) {
            throw new IllegalArgumentException("As senhas não são iguais.");
        }
        u.setEmail(padronizar(u.getEmail()));
        if (udao.obterPorEmail(u.getEmail()) != null) {
            throw new IllegalArgumentException("Já existe uma conta com este e-mail.");
        }
        u.setSenha(Senha.gerar(senha));
        return udao.inserirUsuario(u);
    }

    /** Cria o administrador ou, se a conta já existir, atualiza a senha dela. */
    public void garantirAdmin(String email, String senha) {
        Usuario u = udao.obterPorEmail(padronizar(email));
        int id;
        if (u != null) {
            id = u.getId();
        } else {
            Usuario novo = new Usuario();
            novo.setNome("Administrador");
            novo.setEmail(padronizar(email));
            novo.setTelefone("");
            novo.setSenha(Senha.gerar(senha));
            id = udao.inserirUsuario(novo);
        }
        udao.tornarAdmin(id, Senha.gerar(senha));
    }

    /** Devolve null quando o e-mail ou a senha estão errados. */
    public Usuario autenticar(String email, String senha) {
        Usuario u = udao.obterPorEmail(padronizar(email));
        return u != null && Senha.confere(senha, u.getSenha()) ? u : null;
    }

    public Usuario obterUsuario(int id) {
        return udao.obterUsuario(id);
    }

    private String padronizar(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
