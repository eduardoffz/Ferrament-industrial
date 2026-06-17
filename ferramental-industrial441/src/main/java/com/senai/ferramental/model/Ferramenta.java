package com.senai.ferramental.model;

public class Ferramenta {

    private Long id;
    private String nome;
    private double horasUso;
    private double vidaUtilMaxima;

    public Ferramenta() {}

    public Ferramenta(String nome, double horasUso, double vidaUtilMaxima) {
        this.nome = nome;
        this.horasUso = horasUso;
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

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

    public double getPercentualDesgaste() {
        if (vidaUtilMaxima <= 0) {
            return 0;
        }
        return (horasUso / vidaUtilMaxima) * 100;
    }
}
