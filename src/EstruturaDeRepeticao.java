import java.util.Scanner;

public class EstruturaDeRepeticao {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();
        int tamanhoNome = nome.length();

        System.out.println("Digite um número positivo para ser exibido:");
        int num1 = scanner.nextInt();
        scanner.nextLine();

        int num2 = 0;

        if (num1 > 0) {
            for (int i = num2; i <= num1; i++) {

                System.out.println(i);
            }

            while (0 <= num1) {

                System.out.println(num1);
                num1--;

            }

            if (tamanhoNome >= 6) {
                for (int i = tamanhoNome; i > 0; i--) {

                    System.out.println(nome);
                }
            } else {
                System.out.println(nome);
            }
        }else {

            System.out.println("Número inválido.");
        }

    }

}
