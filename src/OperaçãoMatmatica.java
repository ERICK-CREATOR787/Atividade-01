import java.util.Scanner;

public class OperaçãoMatmatica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n1 = sc.nextInt();

        System.out.print("Digite outro numero: ");
        int n2 = sc.nextInt();
        System.out.println("1 - Soma\n2 - Subtração\n3 - Multipliação\n4 - Divisão\nDigite a operação desejada: ");
        int operacao = sc.nextInt();
        switch(operacao) {
            case 1:
                int soma = n1 + n2;
                System.out.print("seu resultado é: "+soma); break;
            case 2:
              int subtracao   = n1 - n2;
                System.out.print("seu resultado é: "+subtracao); break;
            case 3:
                int multiplicacao = n1 * n2;
                System.out.print("seu resultado é: "+multiplicacao); break;
            case 4:
                int divisao = n1 / n2;
                System.out.print("seu resultado é: "+divisao); break;
        }
        sc.close();



    }
}
