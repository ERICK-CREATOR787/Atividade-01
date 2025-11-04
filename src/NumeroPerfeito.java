import java.util.Scanner;

public class NumeroPerfeito {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Verificador de Número Perfeito ===");
        System.out.print("Digite um número inteiro positivo: ");
        int numero = entrada.nextInt();

        int somaDivisores = 0;

        // Soma todos os divisores do número (exceto ele mesmo)
        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                somaDivisores += i;
            }
        }

        // Verifica se é perfeito
        if (somaDivisores == numero) {
            System.out.println("\n✅ " + numero + " é um número perfeito!");
        } else {
            System.out.println("\n❌ " + numero + " não é um número perfeito.");
        }

        entrada.close();
    }
}

