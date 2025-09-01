package br.edu.unicesumar.classes;

public class CarroCorrida extends Carro {
    public CarroCorrida(String nome, double velocidadeMaxima) {
        super(nome, velocidadeMaxima);
    }
    
    @Override
    public void turbo() {
        System.out.println(getNome() + " ativou turbo de corrida! 💨");
        super.turbo();
    }
    
    public void nitro() {
        System.out.println(getNome() + " usou NITRO! ⚡");
    }
    
    @Override
    public void exibirInfo() {
        System.out.println("🏁 Carro de Corrida: " + getNome() + 
                          ", Velocidade Máxima: " + getVelocidadeMaxima() + " km/h");
    }
}
