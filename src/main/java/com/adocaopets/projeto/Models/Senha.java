package com.adocaopets.projeto.Models;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * A senha nunca é gravada como foi digitada: o banco guarda um código (hash)
 * gerado com PBKDF2 e um valor aleatório (salt) diferente para cada usuário.
 */
public final class Senha {

    private static final int REPETICOES = 210_000;

    private Senha() {
    }

    /** Devolve o texto "salt:hash" que vai para o banco. */
    public static String gerar(String senha) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        Base64.Encoder base64 = Base64.getEncoder();
        return base64.encodeToString(salt) + ":" + base64.encodeToString(hash(senha, salt));
    }

    public static boolean confere(String senha, String gravada) {
        String[] partes = gravada.split(":");
        Base64.Decoder base64 = Base64.getDecoder();
        byte[] salt = base64.decode(partes[0]);
        return MessageDigest.isEqual(hash(senha, salt), base64.decode(partes[1]));
    }

    private static byte[] hash(String senha, byte[] salt) {
        try {
            PBEKeySpec dados = new PBEKeySpec(senha.toCharArray(), salt, REPETICOES, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(dados).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível proteger a senha.", e);
        }
    }
}
