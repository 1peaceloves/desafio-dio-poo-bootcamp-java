package br.com.dio.desafio.dominio;

import java.time.LocalDate;

/**
 * Classe que representa uma Mentoria
 * Aplicando o pilar da HERANÇA (herda de Conteudo)
 * Aplicando o pilar do POLIMORFISMO (sobrescreve o método calcularXp)
 */
public class Mentoria extends Conteudo {
    
    private LocalDate data;
    
    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d;
    }
    
    public Mentoria() {
    }
    
    // Getter e Setter - ENCAPSULAMENTO
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", data=" + data +
                '}';
    }
}
