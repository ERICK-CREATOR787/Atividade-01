import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Sequência de Fibonacci ===");
        System.out.print("Digite quantos termos deseja exibir: ");
        int termos = entrada.nextInt();

        int primeiro = 0;
        int segundo = 1;

        System.out.println("\nSequência de Fibonacci com " + termos + " termos:");

        for (int i = 1; i <= termos; i++) {
            System.out.print(primeiro + " ");

            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;
        }

        entrada.close();
    }
}

