package br.edu.unicesumar.classes;

public class CarroEsportivo extends Carro {
    public CarroEsportivo(String nome, double velocidadeMaxima) {
        super(nome, velocidadeMaxima);
    }
    
    @Override
    public void turbo() {
        System.out.println(getNome() + " ativou turbo esportivo! 🚀");
        super.turbo();
    }
    
    @Override
    public void exibirInfo() {
        System.out.println("🏎️ Carro Esportivo: " + getNome() + 
                          ", Velocidade Máxima: " + getVelocidadeMaxima() + " km/h");
    }
}
