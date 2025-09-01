package br.edu.unicesumar.classes;

public class Carro {
    private String nome;
    private double velocidadeMaxima;
    private int aceleracao;
    
    public Carro(String nome, double velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;
        this.aceleracao = 5;
    }
    
    public String getNome() {
        return nome;
    }
    
    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }
    
    public int getAceleracao() {
        return aceleracao;
    }
    
    public void turbo() {
        System.out.println(nome + " ativou turbo!");
        velocidadeMaxima *= 1.2;
    }
    
    public void exibirInfo() {
        System.out.println("Carro: " + nome + ", Velocidade Máxima: " + velocidadeMaxima + " km/h");
    }
}
