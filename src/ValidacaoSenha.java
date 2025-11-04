import java.util.Scanner;

public class ValidacaoSenha {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Validação de Senha ===");
        System.out.print("Digite sua senha: ");
        String senha = entrada.nextLine();

        boolean temMaiuscula = false;
        boolean temMinuscula = false;
        boolean temNumero = false;
        boolean temEspecial = false;

        if (senha.length() >= 8) {
            for (int i = 0; i < senha.length(); i++) {
                char c = senha.charAt(i);

                if (Character.isUpperCase(c)) {
                    temMaiuscula = true;
                } else if (Character.isLowerCase(c)) {
                    temMinuscula = true;
                } else if (Character.isDigit(c)) {
                    temNumero = true;
                } else {
                    temEspecial = true;
                }
            }

            if (temMaiuscula && temMinuscula && temNumero && temEspecial) {
                System.out.println("\n✅ Senha válida! Boa escolha!");
            } else {
                System.out.println("\n❌ Senha inválida!");
                System.out.println("A senha deve conter:");
                if (!temMaiuscula) System.out.println("- Pelo menos uma letra MAIÚSCULA");
                if (!temMinuscula) System.out.println("- Pelo menos uma letra minúscula");
                if (!temNumero) System.out.println("- Pelo menos um número");
                if (!temEspecial) System.out.println("- Pelo menos um caractere especial (!@#$%&* etc.)");
            }

        } else {
            System.out.println("\n❌ Senha muito curta! Deve ter pelo menos 8 caracteres.");
        }

        entrada.close();
    }
}

