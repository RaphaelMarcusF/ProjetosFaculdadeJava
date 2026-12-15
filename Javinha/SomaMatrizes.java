import java.util.Scanner;

public class SomaMatrizes {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        // 1. Tamanho da matriz
        System.out.print("Digite o número de linhas: ");
        int linhas = leia.nextInt();

        System.out.print("Digite o número de colunas: ");
        int colunas = leia.nextInt();

        // 2. Criando as matrizes
        int[][] A = new int[linhas][colunas];
        int[][] B = new int[linhas][colunas];
        int[][] soma = new int[linhas][colunas];

        // 3. Lendo matriz A
        System.out.println("\nDigite os valores da matriz A:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                A[i][j] = leia.nextInt();
            }
        }

        // 4. Lendo matriz B
        System.out.println("\nDigite os valores da matriz B:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                B[i][j] = leia.nextInt();
            }
        }

        // 5. Somando as matrizes
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                soma[i][j] = A[i][j] + B[i][j];
            }
        }

        // 6. Exibindo resultado
        System.out.println("\nResultado (A + B):");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(soma[i][j] + "\t");
            }
            System.out.println();
        }

        leia.close();
    }
}