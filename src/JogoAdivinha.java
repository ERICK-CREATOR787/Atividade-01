import java.util.Scanner;
import java.util.Random;

public class JogoAdivinha {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // número entre 1 e 100
        int tentativa;
        int tentativas = 0;

        System.out.println("=== Jogo de Adivinhação ===");
        System.out.println("Tente adivinhar o número entre 1 e 100!");

        do {
            System.out.print("Digite seu palpite: ");
            tentativa = entrada.nextInt();
            tentativas++;

            if (tentativa < numeroSecreto) {
                System.out.println("O número secreto é MAIOR!");
            } else if (tentativa > numeroSecreto) {
                System.out.println("O número secreto é MENOR!");
            } else {
                System.out.println("\n🎉 Parabéns! Você acertou!");
                System.out.println("O número secreto era: " + numeroSecreto);
                System.out.println("Número de tentativas: " + tentativas);
            }

        } while (tentativa != numeroSecreto);

        entrada.close();
    }
}

