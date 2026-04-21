
import java.util.Scanner;

public class calculadoradearcanos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora de Arcanos Maiores ===");

        // Entrada dos números separados
        System.out.print("Digite o dia que você nasceu: ");
        int n1 = scanner.nextInt();

        System.out.print("Digite o mês que você nasceu: ");
        int n2 = scanner.nextInt();

        System.out.print("Digite o digite o primeiro digito do ano que você nasceu: ");
        int n3 = scanner.nextInt();

        System.out.print("Digite o digite o segundo digito do ano que você nasceu: ");
        int n4 = scanner.nextInt();

        System.out.print("Digite o digite o terceiro digito do ano que você nasceu: ");
        int n5 = scanner.nextInt();

        System.out.print("Digite o digite o terceiro digito do ano que você nasceu: ");
        int n6 = scanner.nextInt();

        // Soma
        int soma = n1 + n2 + n3 + n4 + n5 + n6;

        // Redução para 1 a 22
        int arcano = soma % 22;
        if (arcano == 0) {
            arcano = 22;
        }


        // Resultado
        System.out.println("Soma total: " + soma);
        System.out.println("Arcano correspondente: " + arcano + " - " + obterArcano(arcano));

        scanner.close();
    }

    public static String obterArcano(int numero) {
        switch (numero) {
            case 1: return "O Mago";
            case 2: return "A Sacerdotisa";
            case 3: return "A Imperatriz";
            case 4: return "O Imperador";
            case 5: return "O Hierofante";
            case 6: return "Os Enamorados";
            case 7: return "O Carro";
            case 8: return "A Justiça";
            case 9: return "O Eremita";
            case 10: return "A Roda da Fortuna";
            case 11: return "A Força";
            case 12: return "O Enforcado";
            case 13: return "A Morte";
            case 14: return "A Temperança";
            case 15: return "O Diabo";
            case 16: return "A Torre";
            case 17: return "A Estrela";
            case 18: return "A Lua";
            case 19: return "O Sol";
            case 20: return "O Julgamento";
            case 21: return "O Mundo";
            case 22: return "O Louco";
            default: return "Desconhecido";
        }
    }
}