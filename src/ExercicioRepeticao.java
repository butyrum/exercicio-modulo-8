import java.util.Scanner;

public class ExercicioRepeticao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite um número positivo: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Por favor, digite um número positivo.");
            return;
        }


        System.out.println("\nCrescente:");
        for (int i = 0; i <= n; i++) {
            System.out.print(i + " ");
        }


        System.out.println("\n\nDecrescente:");
        for (int i = n; i >= 0; i--) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nResultado do Nome:");
        if (nome.length() > 6) {
            for (int i = 0; i < n; i++) {
                System.out.println(nome);
            }
        } else {
            System.out.println(nome);
        }

        scanner.close();
    }
}