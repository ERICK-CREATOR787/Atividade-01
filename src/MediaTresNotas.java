import java.util.Scanner;

public class MediaTresNotas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Cálculo da Média de Três Notas ===");

        System.out.print("Digite a primeira nota: ");
        double nota1 = entrada.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = entrada.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = entrada.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("\nA média das notas é: " + media);

        if (media >= 7.0) {
            System.out.println("Situação: Aprovado ✅");
        } else if (media >= 5.0) {
            System.out.println("Situação: Recuperação ⚠️");
        } else {
            System.out.println("Situação: Reprovado ❌");
        }

        entrada.close();
    }
}
