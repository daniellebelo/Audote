package com.adocaopets.projeto.Models;

public class Pet {

    private int id;
    private String nome;
    private String especie;
    private String descricao;
    private String selo;
    private String seloCor;
    private boolean novo;
    private boolean favorito;
    private String temperamento;
    private Integer idadeNumero;
    private String idadeUnidade;
    private String porte;
    private String estado;
    private String cidade;
    private String foto;
    private boolean disponivel = true;
    private String contatoEmail;
    private String contatoTelefone;

    public Pet() {
    }

    /** Texto do cartão, como "8 meses" ou "1 ano". */
    public String getIdade() {
        if (idadeNumero == null) {
            return "";
        }
        boolean um = idadeNumero == 1;
        if ("MESES".equals(idadeUnidade)) {
            return idadeNumero + (um ? " mês" : " meses");
        }
        return idadeNumero + (um ? " ano" : " anos");
    }

    /** Texto do cartão, como "Santos - SP". */
    public String getLocal() {
        return cidade + " - " + estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getSelo() {
        return selo;
    }

    public void setSelo(String selo) {
        this.selo = selo;
    }

    public String getSeloCor() {
        return seloCor;
    }

    public void setSeloCor(String seloCor) {
        this.seloCor = seloCor;
    }

    public boolean isNovo() {
        return novo;
    }

    public void setNovo(boolean novo) {
        this.novo = novo;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public String getTemperamento() {
        return temperamento;
    }

    public void setTemperamento(String temperamento) {
        this.temperamento = temperamento;
    }

    public Integer getIdadeNumero() {
        return idadeNumero;
    }

    public void setIdadeNumero(Integer idadeNumero) {
        this.idadeNumero = idadeNumero;
    }

    public String getIdadeUnidade() {
        return idadeUnidade;
    }

    public void setIdadeUnidade(String idadeUnidade) {
        this.idadeUnidade = idadeUnidade;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getContatoEmail() {
        return contatoEmail;
    }

    public void setContatoEmail(String contatoEmail) {
        this.contatoEmail = contatoEmail;
    }

    public String getContatoTelefone() {
        return contatoTelefone;
    }

    public void setContatoTelefone(String contatoTelefone) {
        this.contatoTelefone = contatoTelefone;
    }

    /** Endereço que abre a conversa no WhatsApp (55 é o código do Brasil). */
    public String getLinkWhatsapp() {
        String numero = Contato.numeros(contatoTelefone);
        if (numero.length() <= 11) {
            numero = "55" + numero;
        }
        return "https://wa.me/" + numero;
    }
}
