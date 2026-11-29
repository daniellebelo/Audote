package com.adocaopets.projeto.Models;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Estados e cidades das listas do cadastro. São todos os estados, com apenas
 * algumas cidades de cada um. Para incluir cidades, acrescente-as na linha do
 * estado, separadas por ponto e vírgula. O back-end pode trocar por uma tabela.
 */
public final class Localidades {

    private static final Map<String, String> ESTADOS = new LinkedHashMap<>();
    private static final Map<String, List<String>> CIDADES = new LinkedHashMap<>();

    static {
        estado("AC", "Acre", "Cruzeiro do Sul;Rio Branco");
        estado("AL", "Alagoas", "Arapiraca;Maceió");
        estado("AP", "Amapá", "Macapá;Santana");
        estado("AM", "Amazonas", "Manaus;Parintins");
        estado("BA", "Bahia", "Feira de Santana;Salvador;Vitória da Conquista");
        estado("CE", "Ceará", "Caucaia;Fortaleza;Juazeiro do Norte");
        estado("DF", "Distrito Federal", "Brasília");
        estado("ES", "Espírito Santo", "Serra;Vila Velha;Vitória");
        estado("GO", "Goiás", "Anápolis;Aparecida de Goiânia;Goiânia");
        estado("MA", "Maranhão", "Imperatriz;São Luís");
        estado("MT", "Mato Grosso", "Cuiabá;Rondonópolis;Várzea Grande");
        estado("MS", "Mato Grosso do Sul", "Campo Grande;Dourados");
        estado("MG", "Minas Gerais", "Belo Horizonte;Contagem;Juiz de Fora;Uberlândia");
        estado("PA", "Pará", "Ananindeua;Belém;Santarém");
        estado("PB", "Paraíba", "Campina Grande;João Pessoa");
        estado("PR", "Paraná", "Curitiba;Londrina;Maringá");
        estado("PE", "Pernambuco", "Caruaru;Jaboatão dos Guararapes;Recife");
        estado("PI", "Piauí", "Parnaíba;Teresina");
        estado("RJ", "Rio de Janeiro", "Duque de Caxias;Niterói;Rio de Janeiro;São Gonçalo");
        estado("RN", "Rio Grande do Norte", "Mossoró;Natal");
        estado("RS", "Rio Grande do Sul", "Caxias do Sul;Pelotas;Porto Alegre");
        estado("RO", "Rondônia", "Ji-Paraná;Porto Velho");
        estado("RR", "Roraima", "Boa Vista;Rorainópolis");
        estado("SC", "Santa Catarina", "Blumenau;Florianópolis;Joinville");
        estado("SP", "São Paulo", "Bertioga;Campinas;Cubatão;Guarujá;Guarulhos;Itanhaém;Mongaguá;"
                + "Osasco;Peruíbe;Praia Grande;Ribeirão Preto;Santo André;Santos;São Bernardo do Campo;"
                + "São José dos Campos;São Paulo;São Vicente;Sorocaba");
        estado("SE", "Sergipe", "Aracaju;Lagarto");
        estado("TO", "Tocantins", "Araguaína;Palmas");
    }

    private Localidades() {
    }

    private static void estado(String uf, String nome, String cidades) {
        ESTADOS.put(uf, nome);
        CIDADES.put(uf, Arrays.asList(cidades.split(";")));
    }

    /** Sigla e nome de cada estado. */
    public static Map<String, String> estados() {
        return ESTADOS;
    }

    public static List<String> cidades(String uf) {
        return CIDADES.getOrDefault(uf, List.of());
    }
}
