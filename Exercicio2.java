import java.util.Arrays;
import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos números deseja informar? ");
        int n = scanner.nextInt();
        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Vetor original: " + Arrays.toString(numeros));

        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) {
                // par: multiplica por 2
                numeros[i] = numeros[i] * 2;
            } else {
                // ímpar: eleva ao quadrado
                numeros[i] = (int) Math.pow(numeros[i], 2);
            }
        }

        System.out.println("Novo vetor:     " + Arrays.toString(numeros));

        scanner.close();
    }
}
