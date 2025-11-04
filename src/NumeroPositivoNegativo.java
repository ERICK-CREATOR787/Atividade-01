import java.util.Scanner;

public class NumeroPositivoNegativo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Verificador de Número ===");
        System.out.print("Digite um número: ");
        double numero = entrada.nextDouble();

        if (numero > 0) {
            System.out.println("O número " + numero + " é POSITIVO.");
        } else if (numero < 0) {
            System.out.println("O número " + numero + " é NEGATIVO.");
        } else {
            System.out.println("O número é ZERO.");
        }

        entrada.close();
    }
}

