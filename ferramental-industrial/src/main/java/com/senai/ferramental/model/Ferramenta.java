package com.senai.ferramental.model;

/**
 * Exercicio 2: Classe de Modelo - Ferramenta
 * 
 * Representa uma ferramenta/equipamento industrial monitorado pelo sistema.
 * POJO puro sem anotacoes JPA - persistencia manual via JDBC.
 */
public class Ferramenta {

    private Long id;
    private String nome;
    private double horasUso;
    private double vidaUtilMaxima;

    // Construtores
    public Ferramenta() {}

    public Ferramenta(String nome, double horasUso, double vidaUtilMaxima) {
        this.nome = nome;
        this.horasUso = horasUso;
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

    // ========== Getters e Setters ==========

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getHorasUso() {
        return horasUso;
    }

    public void setHorasUso(double horasUso) {
        this.horasUso = horasUso;
    }

    public double getVidaUtilMaxima() {
        return vidaUtilMaxima;
    }

    public void setVidaUtilMaxima(double vidaUtilMaxima) {
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

    // ========== Desafio de Logica ==========

    /**
     * Calcula e retorna a porcentagem de desgaste da ferramenta.
     * Formula: (horasUso / vidaUtilMaxima) * 100
     * 
     * @return percentual de desgaste (0 a 100+)
     */
    public double getPercentualDesgaste() {
        if (vidaUtilMaxima <= 0) {
            return 0;
        }
        return (horasUso / vidaUtilMaxima) * 100;
    }
}
