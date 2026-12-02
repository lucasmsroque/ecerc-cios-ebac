import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1) Preenche o vetor com n números digitados no console
        System.out.print("Quantos números deseja informar? ");
        int n = scanner.nextInt();
        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // 2) Ordena com Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }

        System.out.print("Vetor ordenado: ");
        for (int i = 0; i < n; i++) {
            System.out.print(numeros[i] + (i < n - 1 ? ", " : "\n"));
        }

        // 3) Lê um nome e conta as vogais usando um vetor de char
        scanner.nextLine(); // consome a quebra de linha que sobrou do nextInt()
        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        char[] letras = nome.toLowerCase().toCharArray();
        int vogais = 0;

        for (char letra : letras) {
            if ("aeiouáàâãéêíóôõúü".indexOf(letra) >= 0) {
                vogais++;
            }
        }

        System.out.println("O nome \"" + nome + "\" possui " + vogais + " vogal(is).");

        scanner.close();
    }
}
