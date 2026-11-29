package com.adocaopets.projeto.Models;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.Collator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Estados e cidades das listas do site. Os municípios são lidos do arquivo
 * cidades.csv, com uma linha "UF;Cidade" para cada um.
 */
public final class Localidades {

    private static final Map<String, String> ESTADOS = new LinkedHashMap<>();
    private static final Map<String, List<String>> CIDADES = new LinkedHashMap<>();

    static {
        ESTADOS.put("AC", "Acre");
        ESTADOS.put("AL", "Alagoas");
        ESTADOS.put("AP", "Amapá");
        ESTADOS.put("AM", "Amazonas");
        ESTADOS.put("BA", "Bahia");
        ESTADOS.put("CE", "Ceará");
        ESTADOS.put("DF", "Distrito Federal");
        ESTADOS.put("ES", "Espírito Santo");
        ESTADOS.put("GO", "Goiás");
        ESTADOS.put("MA", "Maranhão");
        ESTADOS.put("MT", "Mato Grosso");
        ESTADOS.put("MS", "Mato Grosso do Sul");
        ESTADOS.put("MG", "Minas Gerais");
        ESTADOS.put("PA", "Pará");
        ESTADOS.put("PB", "Paraíba");
        ESTADOS.put("PR", "Paraná");
        ESTADOS.put("PE", "Pernambuco");
        ESTADOS.put("PI", "Piauí");
        ESTADOS.put("RJ", "Rio de Janeiro");
        ESTADOS.put("RN", "Rio Grande do Norte");
        ESTADOS.put("RS", "Rio Grande do Sul");
        ESTADOS.put("RO", "Rondônia");
        ESTADOS.put("RR", "Roraima");
        ESTADOS.put("SC", "Santa Catarina");
        ESTADOS.put("SP", "São Paulo");
        ESTADOS.put("SE", "Sergipe");
        ESTADOS.put("TO", "Tocantins");

        carregarCidades();
    }

    private Localidades() {
    }

    private static void carregarCidades() {
        for (String uf : ESTADOS.keySet()) {
            CIDADES.put(uf, new ArrayList<>());
        }
        try (InputStream arquivo = Localidades.class.getResourceAsStream("/cidades.csv")) {
            String texto = new String(arquivo.readAllBytes(), StandardCharsets.UTF_8);
            texto.lines().forEach(linha -> {
                String[] partes = linha.split(";");
                CIDADES.get(partes[0]).add(partes[1]);
            });
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler a lista de cidades.", e);
        }
        // Ordem alfabética do português (Águas antes de Bauru)
        Collator ordem = Collator.getInstance(Locale.forLanguageTag("pt-BR"));
        CIDADES.values().forEach(lista -> lista.sort(ordem));
    }

    /** Cidades agrupadas pela sigla: só as do estado informado ou, sem estado, todas. */
    public static Map<String, List<String>> cidadesPorEstado(String uf) {
        return CIDADES.containsKey(uf) ? Map.of(uf, CIDADES.get(uf)) : CIDADES;
    }

    /** Sigla e nome de cada estado. */
    public static Map<String, String> estados() {
        return ESTADOS;
    }

    public static List<String> cidades(String uf) {
        return CIDADES.getOrDefault(uf, List.of());
    }
}
