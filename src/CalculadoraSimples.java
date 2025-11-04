import java.util.Scanner;

public class CalculadoraSimples {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double num1, num2, resultado = 0;
        char operacao;

        System.out.println("=== Calculadora Simples ===");
        System.out.print("Digite o primeiro número: ");
        num1 = entrada.nextDouble();

        System.out.print("Escolha a operação (+, -, *, /): ");
        operacao = entrada.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        num2 = entrada.nextDouble();

        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Erro: não é possível dividir por zero!");
                    entrada.close();
                    return;
                }
                resultado = num1 / num2;
                break;
            default:
                System.out.println("Operação inválida!");
                entrada.close();
                return;
        }

        System.out.println("Resultado: " + resultado);
        entrada.close();
    }
}