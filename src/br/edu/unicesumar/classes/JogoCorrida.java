package br.edu.unicesumar.classes;

import java.util.Random;

public class JogoCorrida {
    private Pista pista;
    private Carro jogador;
    private Carro[] adversarios;
    private boolean jogoAtivo;
    
    public JogoCorrida() {
        pista = new Pista("Circuito Principal", 5000);
        jogoAtivo = false;
    }
    
    public void iniciarJogo(int escolhaCarro) {
        switch (escolhaCarro) {
            case 1:
                jogador = new CarroEsportivo("Seu Carro", 200);
                break;
            case 2:
                jogador = new CarroCorrida("Seu Carro", 250);
                break;
            case 3:
                jogador = new CarroRua("Seu Carro", 180);
                break;
            default:
                jogador = new CarroEsportivo("Seu Carro", 200);
        }
        
        criarAdversarios();
        jogoAtivo = true;
        executarCorrida();
    }
    
    private void criarAdversarios() {
        adversarios = new Carro[3];
        adversarios[0] = new CarroEsportivo("Rival 1", 190);
        adversarios[1] = new CarroCorrida("Rival 2", 230);
        adversarios[2] = new CarroRua("Rival 3", 170);
    }
    
    private void executarCorrida() {
        Random random = new Random();
        System.out.println("\n=== CORRIDA INICIADA ===");
        System.out.println("Pista: " + pista.getNome() + " (" + pista.getComprimento() + "m)");
        
        while (jogoAtivo) {
            // Jogador se move
            double velocidadeJogador = jogador.getVelocidadeMaxima() * (0.7 + random.nextDouble() * 0.3);
            pista.atualizarPosicao(jogador, velocidadeJogador);
            
            // Adversários se movem
            for (Carro adversario : adversarios) {
                double velocidadeAdversario = adversario.getVelocidadeMaxima() * (0.6 + random.nextDouble() * 0.4);
                pista.atualizarPosicao(adversario, velocidadeAdversario);
            }
            
            exibirStatusCorrida();
            
            // Verificar se alguém terminou
            if (pista.getPosicao(jogador) >= pista.getComprimento()) {
                System.out.println("\n🎉 VOCÊ VENCEU A CORRIDA! 🎉");
                jogoAtivo = false;
            }
            
            for (Carro adversario : adversarios) {
                if (pista.getPosicao(adversario) >= pista.getComprimento()) {
                    System.out.println("\n😞 " + adversario.getNome() + " venceu a corrida!");
                    jogoAtivo = false;
                    break;
                }
            }
            
            try {
                Thread.sleep(1000); // Pausa de 1 segundo entre as atualizações
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void exibirStatusCorrida() {
        System.out.println("\n--- Status da Corrida ---");
        System.out.println(jogador.getNome() + ": " + pista.getPosicao(jogador) + "m");
        
        for (Carro adversario : adversarios) {
            System.out.println(adversario.getNome() + ": " + pista.getPosicao(adversario) + "m");
        }
    }
}