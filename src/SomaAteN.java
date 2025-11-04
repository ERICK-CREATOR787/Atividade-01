import java.util.Scanner;

public class SomaAteN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Soma de 1 até N ===");
        System.out.print("Digite um número inteiro positivo: ");
        int n = entrada.nextInt();

        int soma = 0;

        if (n < 1) {
            System.out.println("Por favor, digite um número maior que 0.");
        } else {
            for (int i = 1; i <= n; i++) {
                soma += i; // soma = soma + i
            }

            System.out.println("A soma de 1 até " + n + " é: " + soma);
        }

        entrada.close();
    }
}

