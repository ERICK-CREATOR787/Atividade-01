import java.util.Scanner;

public class MaiorMenorNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Maior e Menor de N Números ===");
        System.out.print("Quantos números você quer digitar? ");
        int quantidade = entrada.nextInt();

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida!");
        } else {
            System.out.print("Digite o 1º número: ");
            int numero = entrada.nextInt();

            int maior = numero;
            int menor = numero;

            for (int i = 2; i <= quantidade; i++) {
                System.out.print("Digite o " + i + "º número: ");
                numero = entrada.nextInt();

                if (numero > maior) {
                    maior = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }

            System.out.println("\n✅ O maior número digitado foi: " + maior);
            System.out.println("✅ O menor número digitado foi: " + menor);
        }

        entrada.close();
    }
}

