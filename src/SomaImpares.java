import java.util.Scanner;

public class SomaImpares {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Soma de Dois Números Ímpares ===");

        System.out.print("Digite o primeiro número: ");
        int num1 = entrada.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = entrada.nextInt();

        if (num1 % 2 != 0 && num2 % 2 != 0) {
            int soma = num1 + num2;
            System.out.println("\nOs dois números são ímpares!");
            System.out.println("A soma de " + num1 + " + " + num2 + " = " + soma);
        } else {
            System.out.println("\nErro! Ambos os números precisam ser ímpares.");
        }

        entrada.close();
    }
}

