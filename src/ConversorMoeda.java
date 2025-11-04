import java.util.Scanner;

public class ConversorMoeda {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Taxas de câmbio (você pode atualizar conforme desejar)
        double dolar = 5.70; // 1 USD = 5.70 BRL
        double euro = 6.10;  // 1 EUR = 6.10 BRL
        double libra = 7.00; // 1 GBP = 7.00 BRL

        System.out.println("=== Conversor de Moedas ===");
        System.out.print("Digite o valor em reais (R$): ");
        double reais = entrada.nextDouble();

        System.out.println("\nEscolha a moeda para converter:");
        System.out.println("1 - Dólar (USD)");
        System.out.println("2 - Euro (EUR)");
        System.out.println("3 - Libra (GBP)");
        System.out.print("Opção: ");
        int opcao = entrada.nextInt();

        double convertido;

        switch (opcao) {
            case 1:
                convertido = reais / dolar;
                System.out.printf("R$ %.2f equivalem a US$ %.2f%n", reais, convertido);
                break;
            case 2:
                convertido = reais / euro;
                System.out.printf("R$ %.2f equivalem a € %.2f%n", reais, convertido);
                break;
            case 3:
                convertido = reais / libra;
                System.out.printf("R$ %.2f equivalem a £ %.2f%n", reais, convertido);
                break;
            default:
                System.out.println("Opção inválida!");
        }

        entrada.close();
    }
}

