import java.util.Scanner;

public class TabelaMultiplicacao {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Tabela de Multiplicação ===");
        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = entrada.nextInt();

        System.out.println("\nTabuada do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        entrada.close();
    }
}

