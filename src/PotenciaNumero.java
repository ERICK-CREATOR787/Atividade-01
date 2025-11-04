import java.util.Scanner;

public class PotenciaNumero {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Cálculo de Potência ===");
        System.out.print("Digite a base: ");
        double base = entrada.nextDouble();

        System.out.print("Digite o expoente: ");
        double expoente = entrada.nextDouble();

        double resultado = Math.pow(base, expoente);

        System.out.println("\nResultado: " + base + " ^ " + expoente + " = " + resultado);

        entrada.close();
    }
}

