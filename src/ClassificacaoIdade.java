import java.util.Scanner;

public class ClassificacaoIdade {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Classificação de Idade ===");
        System.out.print("Digite a idade: ");
        int idade = entrada.nextInt();

        if (idade < 0) {
            System.out.println("Idade inválida! Digite um número positivo.");
        } else if (idade <= 11) {
            System.out.println("Classificação: Criança");
        } else if (idade <= 17) {
            System.out.println("Classificação: Adolescente");
        } else if (idade <= 59) {
            System.out.println("Classificação: Adulto");
        } else {
            System.out.println("Classificação: Idoso");
        }

        entrada.close();
    }
}

