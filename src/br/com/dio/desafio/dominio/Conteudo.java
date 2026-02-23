package br.com.dio.desafio.dominio;

/**
 * Classe abstrata que representa um conteúdo educacional
 * Aplicando o pilar da ABSTRAÇÃO
 */
public abstract class Conteudo {
    
    protected static final double XP_PADRAO = 10d;
    
    private String titulo;
    private String descricao;
    
    public abstract double calcularXp();
    
    // Getters e Setters - Aplicando o pilar do ENCAPSULAMENTO
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
