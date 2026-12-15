import java.util.Scanner;

public class jogoVelha {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        // nomes dos jogadores
        System.out.println("Qual o nome do jogador 1?");
        String p1 = leia.nextLine();

        System.out.println("Qual o nome do jogador 2?");
        String p2 = leia.nextLine();

        // matriz do jogo
        char[][] tabuleiro = new char[3][3];

        // tabuleiro vazio
        for(int linha = 0; linha < 3; linha++){
            for(int coluna = 0; coluna < 3; coluna++){
                tabuleiro[linha][coluna] = '-';
            }
        }

        int jogadas = 0;
        boolean vitoria = false;

        while(jogadas < 9 && !vitoria){

        // mostrar tabuleiro
        System.out.println("   A   B   C");
            for(int linha = 0; linha < 3; linha++){
                System.out.print((linha+1) + " ");

            for(int coluna = 0; coluna < 3; coluna++){
                System.out.print(" " + tabuleiro[linha][coluna] + " ");

                if(coluna < 2){
                    System.out.print("|");
                    }
                }

                System.out.println();

                if(linha < 2){
                    System.out.println("  ---+---+---");
                }
            }

            // Alternar jogadores
            String jogadorAtual;
            char simbolo;

            if(jogadas % 2 == 0){
                jogadorAtual = p1;
                simbolo = 'X';
            }else{
                jogadorAtual = p2;
                simbolo = 'O';
            }

            System.out.println(jogadorAtual + " escolha uma posição (ex: A1)");
            String pos = leia.nextLine().toUpperCase();

            int coluna = pos.charAt(0) - 'A';
            int linha = pos.charAt(1) - '1';

            if(tabuleiro[linha][coluna] == '-'){
                tabuleiro[linha][coluna] = simbolo;
                jogadas++;
            }else{
                System.out.println("Posição já usada!");
                continue;
            }

            // verificar vitória

            for(int i = 0; i < 3; i++){
                if(tabuleiro[i][0] == simbolo && tabuleiro[i][1] == simbolo && tabuleiro[i][2] == simbolo)
                    vitoria = true;
            }

            for(int i = 0; i < 3; i++){
                if(tabuleiro[0][i] == simbolo && tabuleiro[1][i] == simbolo && tabuleiro[2][i] == simbolo)
                    vitoria = true;
            }

            if(tabuleiro[0][0] == simbolo && tabuleiro[1][1] == simbolo && tabuleiro[2][2] == simbolo)
                vitoria = true;

            if(tabuleiro[0][2] == simbolo && tabuleiro[1][1] == simbolo && tabuleiro[2][0] == simbolo)
                vitoria = true;

            if(vitoria){
                System.out.println("Parabéns " + jogadorAtual + " você venceu!");
            }
        }

        if(!vitoria){
            System.out.println("O jogo terminou em empate!");
        }

        leia.close();
    }
}