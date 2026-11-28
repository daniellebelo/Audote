package br.com.audote.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Estados e cidades das listas do cadastro. Os 27 estados estão aqui no código;
 * todos os municípios (dados do IBGE) ficam no arquivo src/main/resources/cidades.txt,
 * uma linha por cidade no formato UF;Cidade. O back-end pode trocar por uma tabela.
 */
public final class Localidades {

    private static final Map<String, String> ESTADOS = new LinkedHashMap<>();
    private static final Map<String, List<String>> CIDADES = new HashMap<>();

    static {
        estado("AC", "Acre");
        estado("AL", "Alagoas");
        estado("AP", "Amapá");
        estado("AM", "Amazonas");
        estado("BA", "Bahia");
        estado("CE", "Ceará");
        estado("DF", "Distrito Federal");
        estado("ES", "Espírito Santo");
        estado("GO", "Goiás");
        estado("MA", "Maranhão");
        estado("MT", "Mato Grosso");
        estado("MS", "Mato Grosso do Sul");
        estado("MG", "Minas Gerais");
        estado("PA", "Pará");
        estado("PB", "Paraíba");
        estado("PR", "Paraná");
        estado("PE", "Pernambuco");
        estado("PI", "Piauí");
        estado("RJ", "Rio de Janeiro");
        estado("RN", "Rio Grande do Norte");
        estado("RS", "Rio Grande do Sul");
        estado("RO", "Rondônia");
        estado("RR", "Roraima");
        estado("SC", "Santa Catarina");
        estado("SP", "São Paulo");
        estado("SE", "Sergipe");
        estado("TO", "Tocantins");
        carregarCidades();
    }

    private Localidades() {
    }

    private static void estado(String uf, String nome) {
        ESTADOS.put(uf, nome);
    }

    private static void carregarCidades() {
        try (InputStream arquivo = Localidades.class.getResourceAsStream("/cidades.txt")) {
            if (arquivo == null) {
                throw new IllegalStateException("Arquivo cidades.txt não encontrado.");
            }
            BufferedReader leitor = new BufferedReader(new InputStreamReader(arquivo, StandardCharsets.UTF_8));
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(";", 2);
                if (partes.length == 2) {
                    CIDADES.computeIfAbsent(partes[0], uf -> new ArrayList<>()).add(partes[1]);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler cidades.txt", e);
        }
    }

    /** Sigla e nome de cada estado. */
    public static Map<String, String> estados() {
        return ESTADOS;
    }

    /** Cidades do estado, em ordem alfabética. */
    public static List<String> cidades(String uf) {
        return CIDADES.getOrDefault(uf, List.of());
    }
}
