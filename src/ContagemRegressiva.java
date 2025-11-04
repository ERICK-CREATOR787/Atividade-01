import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[] args) throws InterruptedException {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Contagem Regressiva ===");
        System.out.print("Digite o número inicial: ");
        int numero = entrada.nextInt();

        System.out.println("\nIniciando contagem regressiva...\n");

        for (int i = numero; i >= 0; i--) {
            System.out.println(i);
            Thread.sleep(500); // pausa de meio segundo entre os números
        }

        System.out.println("\n💥 Fim da contagem! 💥");

        entrada.close();
    }
}

