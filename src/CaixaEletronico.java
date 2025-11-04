import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Simulação de Caixa Eletrônico ===");
        System.out.print("Digite o valor que deseja sacar (múltiplo de 10): R$ ");
        int valor = entrada.nextInt();

        if (valor <= 0) {
            System.out.println("Valor inválido! Digite um valor positivo.");
        } else if (valor % 10 != 0) {
            System.out.println("Valor inválido! O saque deve ser múltiplo de 10.");
        } else {
            int notas100 = valor / 100;
            valor %= 100;

            int notas50 = valor / 50;
            valor %= 50;

            int notas20 = valor / 20;
            valor %= 20;

            int notas10 = valor / 10;

            System.out.println("\n=== Notas entregues ===");
            if (notas100 > 0) System.out.println(notas100 + " nota(s) de R$100");
            if (notas50 > 0) System.out.println(notas50 + " nota(s) de R$50");
            if (notas20 > 0) System.out.println(notas20 + " nota(s) de R$20");
            if (notas10 > 0) System.out.println(notas10 + " nota(s) de R$10");
        }

        entrada.close();
    }
}

