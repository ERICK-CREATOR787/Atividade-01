import java.util.Scanner;

public class FatorialNumero {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Cálculo do Fatorial ===");
        System.out.print("Digite um número inteiro positivo: ");
        int numero = entrada.nextInt();

        if (numero < 0) {
            System.out.println("Não existe fatorial de número negativo!");
        } else {
            long fatorial = 1;

            for (int i = 1; i <= numero; i++) {
                fatorial *= i;
            }

            System.out.println("\nO fatorial de " + numero + " é: " + fatorial);
        }

        entrada.close();
    }
}

