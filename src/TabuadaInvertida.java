import java.util.Scanner;

public class TabuadaInvertida {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Tabuada Invertida ===");
        System.out.print("Digite um número para ver sua tabuada invertida: ");
        int numero = entrada.nextInt();

        System.out.println("\nTabuada invertida do " + numero + ":");
        for (int i = 10; i >= 1; i--) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        entrada.close();
    }
}

