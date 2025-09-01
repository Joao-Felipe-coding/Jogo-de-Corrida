package br.edu.unicesumar.classes;

import java.util.HashMap;
import java.util.Map;

public class Pista {
    private String nome;
    private int comprimento;
    private Map<Carro, Double> posicoes;
    
    public Pista(String nome, int comprimento) {
        this.nome = nome;
        this.comprimento = comprimento;
        this.posicoes = new HashMap<>();
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getComprimento() {
        return comprimento;
    }
    
    public void adicionarCarro(Carro carro) {
        posicoes.put(carro, 0.0);
    }
    
    public void atualizarPosicao(Carro carro, double distancia) {
        double posicaoAtual = posicoes.getOrDefault(carro, 0.0);
        posicoes.put(carro, posicaoAtual + distancia);
    }
    
    public double getPosicao(Carro carro) {
        return posicoes.getOrDefault(carro, 0.0);
    }
    
    public void reiniciarPista() {
        for (Carro carro : posicoes.keySet()) {
            posicoes.put(carro, 0.0);
        }
    }
}
