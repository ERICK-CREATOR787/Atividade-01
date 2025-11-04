import java.util.Scanner;

public class NumeroPrimo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Verificador de Número Primo ===");
        System.out.print("Digite um número inteiro positivo: ");
        int numero = entrada.nextInt();

        if (numero <= 1) {
            System.out.println(numero + " não é um número primo ❌");
        } else {
            boolean primo = true;

            for (int i = 2; i <= numero / 2; i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(numero + " é um número primo ✅");
            } else {
                System.out.println(numero + " não é um número primo ❌");
            }
        }

        entrada.close();
    }
}

