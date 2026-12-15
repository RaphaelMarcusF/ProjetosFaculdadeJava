package PilhaHanoi;
import java.util.Scanner;

public class TorreDeHanoi {

    static final int NUM_PECAS = 7;

    static Pilha[] hastes = new Pilha[3];

    static String[] pecasDesenho = {
            "===",
            "=====",
            "=======",
            "=========",
            "===========",
            "=============",
            "==============="
    };

    public static void legenda(String[][] campoMatriz) {
        String[] textoLegenda = {
                "Feito por:",
                "                Raphael Marcus Fernandes",
                "",
                "                       Boa partida!"
        };

        int colunaLegenda = 70;
        for (int i = 0; i < textoLegenda.length; i++) {
            for (int j = 0; j < textoLegenda[i].length(); j++) {
                if ((i) < campoMatriz.length && (colunaLegenda + j) < campoMatriz[0].length) {
                    campoMatriz[i][colunaLegenda + j] = String.valueOf(textoLegenda[i].charAt(j));
                }
            }
        }
    }

    public static void inicializarCampo(int numPecas) {
        for (int i = 0; i < 3; i++) {
            hastes[i] = new Pilha(numPecas);
        }
        
        for (int peca = numPecas; peca >= 1; peca--) {
            hastes[0].empilhar(peca);
        }
    }

    public static void printarCampo(int linhas) {
        int colA = 10, colB = 25, colC = 40;
        String[][] matriz = new String[linhas][150];

        for (int i = 0; i < linhas - 1; i++) {
            matriz[i][colA] = "|";
            matriz[i][colB] = "|";
            matriz[i][colC] = "|";
        }

        for (int haste = 0; haste < 3; haste++) {
            int coluna = (haste == 0) ? colA : (haste == 1 ? colB : colC);
            int linhaAtual = linhas - 2;

            for (int i = 0; i < hastes[haste].tamanho(); i++) {
                int numPeca = hastes[haste].elementoNaPosicao(i);
                String desenho = pecasDesenho[numPeca - 1];
                int centro = coluna - (desenho.length() / 2);
                for (int j = 0; j < desenho.length(); j++) {
                    matriz[linhaAtual][centro + j] = String.valueOf(desenho.charAt(j));
                }
                linhaAtual--; 
            }
        }

        matriz[linhas - 1][colA] = "A";
        matriz[linhas - 1][colB] = "B";
        matriz[linhas - 1][colC] = "C";

        legenda(matriz);

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == null) {
                    System.out.print(" ");
                } else {
                    System.out.print(matriz[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static boolean moverPeca(char origem, char destino) {
        int o = origem - 'A';   
        int d = destino - 'A';

        if (o == d) {
            System.out.println("A origem e o destino não podem ser a mesma haste!");
            return false;
        }

        if (hastes[o].estaVazia()) {
            System.out.println("A haste de origem está vazia!");
            return false;
        }

        if (hastes[d].estaCheia()) {
            System.out.println("A haste de destino está cheia!");
            return false;
        }

        if (!hastes[d].estaVazia() && hastes[d].verTopo() < hastes[o].verTopo()) {
            System.out.println("Não é permitido colocar peça maior sobre peça menor!");
            return false;
        }


        int peca = hastes[o].desempilhar();
        hastes[d].empilhar(peca);

        return true;
    }

    public static void jogar() {

        Scanner sc = new Scanner(System.in);
        int movimentos = 0;
        char d = ' ';
        char o = ' ';

        while (true) {

            printarCampo(9);
            System.out.println("\nMovimento | " + (++movimentos) + " |");

            System.out.print("Origem (A, B, C): ");
            String origemInput = sc.next().toUpperCase();
            if (origemInput.length() != 1 || origemInput.charAt(0) < 'A' || origemInput.charAt(0) > 'C') {
                System.out.println("Entrada inválida! Digite A, B ou C.");
                movimentos--;
                continue;
            }
            o = origemInput.charAt(0);

            System.out.print("Destino (A, B, C): ");
            String destinoInput = sc.next().toUpperCase();
            if (destinoInput.length() != 1 || destinoInput.charAt(0) < 'A' || destinoInput.charAt(0) > 'C') {
                System.out.println("Entrada inválida! Digite A, B ou C.");
                movimentos--;
                continue;
            }
            d = destinoInput.charAt(0);

            if (!moverPeca(o, d)) {
                movimentos--;
                continue;
            }

            if (hastes[2].tamanho() == NUM_PECAS) {
                printarCampo(9);
                System.out.println("Parabéns! Você venceu o jogo em " + movimentos + " movimentos.");
                break;
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
        inicializarCampo(NUM_PECAS);
        jogar();
    }
}
