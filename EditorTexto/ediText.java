import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ediText {

    static ArrayList<String> texto = new ArrayList<>();
    static Scanner ler = new Scanner(System.in);

    static String arquivo = "";
    static boolean alterado = false;

    public static void main(String[] args) {

        int opcao;

        do {

            mostrarTexto();
            menu();

            opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {

                case 1:
                    inserir();
                    break;

                case 2:
                    editar();
                    break;

                case 3:
                    remover();
                    break;

                case 4:
                    abrir();
                    break;

                case 5:
                    salvar();
                    break;

                case 6:
                    sair();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);
    }

    // MENU
    public static void menu() {

        System.out.println("1 - Inserir");
        System.out.println("2 - Editar");
        System.out.println("3 - Remover");
        System.out.println("4 - Abrir");
        System.out.println("5 - Salvar");
        System.out.println("6 - Sair");
        System.out.print("Escolha: ");
    }

    // MOSTRAR TEXTO
    public static void mostrarTexto() {

        System.out.println("\n--- TEXTO ---");

        for (int i = 0; i < texto.size(); i++) {
            System.out.println((i + 1) + " - " + texto.get(i));
        }

        if (texto.isEmpty()) {
            System.out.println("(vazio)");
        }

        System.out.println();
    }

    // INSERIR
    public static void inserir() {
        System.out.print("Digite a linha: ");
        texto.add(ler.nextLine());
        alterado = true;
    }

    // EDITAR
    public static void editar() {
        System.out.print("Linha: ");
        int linha = Integer.parseInt(ler.nextLine());
        System.out.print("Novo texto: ");
        texto.set(linha - 1, ler.nextLine());
        alterado = true;
    }

    // REMOVER
    public static void remover() {
        System.out.print("Linha: ");
        int linha = Integer.parseInt(ler.nextLine());
        texto.remove(linha - 1);
        alterado = true;
    }

    // ABRIR
    public static void abrir() {
        System.out.print("Nome do arquivo: ");
        arquivo = ler.nextLine();

        try {

            BufferedReader br = new BufferedReader(new FileReader(arquivo));

            texto.clear();

            String linha;

            while ((linha = br.readLine()) != null) {
                texto.add(linha);
            }

            br.close();
            alterado = false;

            System.out.println("Arquivo aberto!");

        } catch (Exception e) {

            System.out.println("Erro ao abrir arquivo.");
        }
    }

    // SALVAR
    public static void salvar() {
        try {

            if (arquivo.equals("")) {

                System.out.print("Nome do arquivo: ");
                arquivo = ler.nextLine();
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo));

            for (String linha : texto) {

                bw.write(linha);
                bw.newLine();
            }

            bw.close();
            alterado = false;

            System.out.println("Arquivo salvo!");

        } catch (Exception e) {

            System.out.println("Erro ao salvar.");
        }
    }

    // SAIR
    public static void sair() {

        if (alterado) {
            System.out.print("Salvar antes de sair? (s/n): ");
            if (ler.nextLine().equalsIgnoreCase("s")) {
                salvar();
            }
        }

        System.out.println("Fim do programa.");
    }
}