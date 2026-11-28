package br.com.audote.model;

/**
 * Filtros da página inicial. Cada atributo tem o mesmo nome do parâmetro da URL
 * (/?especie=CAO&porte=PEQUENO...), então o Spring preenche o objeto sozinho.
 */
public class FiltroPet {

    private String especie = "TODOS";
    private String ordem = "proximos";
    private String cidade = "";
    private String porte = "";
    private String idade = "";
    private String filtro = "";
    private boolean castrado;
    private boolean vacinado;

    /** Há algum filtro além de espécie e ordem? (usado para mostrar o botão "Limpar") */
    public boolean isAtivo() {
        return !vazio(cidade) || !vazio(porte) || !vazio(idade) || !vazio(filtro) || castrado || vacinado;
    }

    private static boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    public String getEspecie() {
        return vazio(especie) ? "TODOS" : especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getOrdem() {
        return vazio(ordem) ? "proximos" : ordem;
    }

    public void setOrdem(String ordem) {
        this.ordem = ordem;
    }

    public String getCidade() {
        return cidade == null ? "" : cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getPorte() {
        return porte == null ? "" : porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getIdade() {
        return idade == null ? "" : idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getFiltro() {
        return filtro == null ? "" : filtro;
    }

    public void setFiltro(String filtro) {
        this.filtro = filtro;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    public boolean isVacinado() {
        return vacinado;
    }

    public void setVacinado(boolean vacinado) {
        this.vacinado = vacinado;
    }
}
