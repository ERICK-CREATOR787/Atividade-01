import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double temperatura, resultado;
        int opcao;

        System.out.println("=== Conversor de Temperatura ===");
        System.out.println("Escolha a conversão desejada:");
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Fahrenheit para Celsius");
        System.out.println("3 - Celsius para Kelvin");
        System.out.println("4 - Kelvin para Celsius");
        System.out.print("Opção: ");
        opcao = entrada.nextInt();

        System.out.print("Digite a temperatura: ");
        temperatura = entrada.nextDouble();

        switch (opcao) {
            case 1:
                resultado = (temperatura * 9 / 5) + 32;
                System.out.println(temperatura + " °C = " + resultado + " °F");
                break;
            case 2:
                resultado = (temperatura - 32) * 5 / 9;
                System.out.println(temperatura + " °F = " + resultado + " °C");
                break;
            case 3:
                resultado = temperatura + 273.15;
                System.out.println(temperatura + " °C = " + resultado + " K");
                break;
            case 4:
                resultado = temperatura - 273.15;
                System.out.println(temperatura + " K = " + resultado + " °C");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        entrada.close();
    }
}
