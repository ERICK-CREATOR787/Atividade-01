import java.util.Scanner;

public class AnoBissexto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Verificador de Ano Bissexto ===");
        System.out.print("Digite um ano: ");
        int ano = entrada.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto ✅");
        } else {
            System.out.println(ano + " não é um ano bissexto ❌");
        }

        entrada.close();
    }
}

