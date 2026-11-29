package com.adocaopets.projeto.Models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/** Grava a foto enviada em static/img/pets e devolve o endereço dela. */
@Service
public class FotoService {

    public static final Path PASTA = Path.of("src", "main", "resources", "static", "img", "pets");

    private static final byte[] JPG = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF};
    private static final byte[] PNG = {(byte) 0x89, 'P', 'N', 'G'};

    /**
     * @return o caminho da foto, como "/img/pets/abc.jpg"
     * @throws IllegalArgumentException se o arquivo não for JPG nem PNG
     */
    public String salvar(MultipartFile arquivo) throws IOException {
        byte[] conteudo = arquivo.getBytes();

        String extensao;
        if (comecaCom(conteudo, JPG)) {
            extensao = ".jpg";
        } else if (comecaCom(conteudo, PNG)) {
            extensao = ".png";
        } else {
            throw new IllegalArgumentException("Envie uma foto em JPG ou PNG.");
        }

        // Nome novo, para não usar o nome vindo do computador de quem enviou
        String nome = UUID.randomUUID() + extensao;
        Files.createDirectories(PASTA);
        Files.write(PASTA.resolve(nome), conteudo);
        return "/img/pets/" + nome;
    }

    private boolean comecaCom(byte[] conteudo, byte[] inicio) {
        return conteudo.length >= inicio.length
                && Arrays.equals(Arrays.copyOf(conteudo, inicio.length), inicio);
    }
}
