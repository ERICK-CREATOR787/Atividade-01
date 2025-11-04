public class TabuadaCompleta {
    public static void main(String[] args) {
        System.out.println("=== TABUADA COMPLETA DE 1 A 10 ===\n");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabuada do " + i + ":");
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println(); // linha em branco entre tabuadas
        }

        System.out.println("=== FIM DA TABUADA ===");
    }
}

