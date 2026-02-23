package br.com.dio.desafio.dominio;

/**
 * Classe que representa um Curso
 * Aplicando o pilar da HERANÇA (herda de Conteudo)
 * Aplicando o pilar do POLIMORFISMO (sobrescreve o método calcularXp)
 */
public class Curso extends Conteudo {
    
    private int cargaHoraria;
    
    @Override
    public double calcularXp() {
        return XP_PADRAO * cargaHoraria;
    }
    
    public Curso() {
    }
    
    // Getter e Setter - ENCAPSULAMENTO
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    
    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
    
    @Override
    public String toString() {
        return "Curso{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }
}
