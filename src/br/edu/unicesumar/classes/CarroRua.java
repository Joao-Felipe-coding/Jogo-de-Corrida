package br.edu.unicesumar.classes;

public class CarroRua extends Carro {
    public CarroRua(String nome, double velocidadeMaxima) {
        super(nome, velocidadeMaxima);
    }
    
    @Override
    public void turbo() {
        System.out.println(getNome() + " ativou turbo básico!");
        super.turbo();
    }
    
    public void economizarCombustivel() {
        System.out.println(getNome() + " está economizando combustivel! ⛽");
    }
    
    @Override
    public void exibirInfo() {
        System.out.println("🚗 Carro de Rua: " + getNome() + 
                          ", Velocidade Máxima: " + getVelocidadeMaxima() + " km/h");
    }
}
