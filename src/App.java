import br.edu.unicesumar.classes.JogoCorrida;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JogoCorrida jogo = new JogoCorrida();
        
        System.out.println("=== JOGO DE CORRIDA ===");
        System.out.println("Escolha seu carro:");
        System.out.println("1. Carro Esportivo");
        System.out.println("2. Carro de Corrida");
        System.out.println("3. Carro de Rua");
        
        int escolha = scanner.nextInt();
        jogo.iniciarJogo(escolha);
        scanner.close();
    }
}


