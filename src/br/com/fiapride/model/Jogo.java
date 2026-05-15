package br.com.fiapride.model;

public class Jogo {

    private String nome;
    private double tamanhoGB;

    public Jogo(String nome, double tamanhoGB) {
        this.nome = nome;
        this.tamanhoGB = tamanhoGB;
    }

    public String getNome() { return this.nome; }
    public double getTamanhoGB() { return this.tamanhoGB; }
}
