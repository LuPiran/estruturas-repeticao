import java.util.Scanner;

public class EstruturasRepeticao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Informe um número positivo: ");
        int numero = scanner.nextInt();

        System.out.println();
        System.out.println("Contagem crescente:");
        for (int i = 0; i <= numero; i++) {
            System.out.println(i);
        }

        System.out.println();
        System.out.println("Contagem decrescente:");
        int i = numero;
        while (i >= 0) {
            System.out.println(i);
            i--;
        }

        System.out.println();
        if (nome.length() > 6) {
            for (int vez = 0; vez < numero; vez++) {
                System.out.println(nome);
            }
        } else {
            System.out.println(nome);
        }

        scanner.close();
    }
}
