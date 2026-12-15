import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class teste{
    static ArrayList<String> texto = new ArrayList<>();
    static Scanner ler = new Scanner(System.in);

    static String nomeArquivo = "";
    static boolean alterado = false;

    public static void main(String[] args) {

        int opcao;

        do {

            mostrarTexto();
            menu();

            try {

                opcao = Integer.parseInt(ler.nextLine());

                switch (opcao) {

                    case 1:
                        inserirLinha();
                        break;

                    case 2:
                        editarLinha();
                        break;

                    case 3:
                        removerLinha();
                        break;

                    case 4:
                        abrirArquivo();
                        break;

                    case 5:
                        salvarArquivo();
                        break;

                    case 6:
                        sairPrograma();
                        opcao = 0;
                        break;

                    default:
                        System.out.println("Opção inválida!");

                }

            } catch (NumberFormatException e) {

                System.out.println("Digite apenas números do menu!");
                opcao = -1;

            }

        } while (opcao != 0);

    }

    // MENU
    public static void menu() {

        System.out.println("\n===== EDITOR DE TEXTO =====");
        System.out.println("1 - Inserir linha");
        System.out.println("2 - Editar linha");
        System.out.println("3 - Remover linha");
        System.out.println("4 - Abrir arquivo");
        System.out.println("5 - Salvar arquivo");
        System.out.println("6 - Sair");
        System.out.print("Escolha: ");

    }

    // MOSTRAR TEXTO
    public static void mostrarTexto() {

        System.out.println("\n========== TEXTO ==========");

        if (texto.isEmpty()) {

            System.out.println("(Texto vazio)");

        } else {

            for (int i = 0; i < texto.size(); i++) {
                System.out.println((i + 1) + " | " + texto.get(i));
            }

        }

        System.out.println("===========================\n");

    }

    // INSERIR
    public static void inserirLinha() {

        System.out.print("Digite a nova linha: ");
        String linha = ler.nextLine();

        texto.add(linha);

        alterado = true;

        System.out.println("Linha adicionada!");

    }

    // EDITAR
    public static void editarLinha() {

        if (texto.isEmpty()) {

            System.out.println("Não há linhas para editar.");
            return;

        }

        try {

            System.out.print("Número da linha: ");
            int linha = Integer.parseInt(ler.nextLine());

            if (linha < 1 || linha > texto.size()) {

                System.out.println("Linha inválida.");
                return;

            }

            System.out.println("Texto atual: " + texto.get(linha - 1));

            System.out.print("Novo texto: ");
            String novoTexto = ler.nextLine();

            texto.set(linha - 1, novoTexto);

            alterado = true;

            System.out.println("Linha editada!");

        } catch (NumberFormatException e) {

            System.out.println("Digite um número válido.");

        }

    }

    // REMOVER
    public static void removerLinha() {

        if (texto.isEmpty()) {

            System.out.println("Não há linhas para remover.");
            return;

        }

        try {

            System.out.print("Número da linha: ");
            int linha = Integer.parseInt(ler.nextLine());

            if (linha < 1 || linha > texto.size()) {

                System.out.println("Linha inválida.");
                return;

            }

            texto.remove(linha - 1);

            alterado = true;

            System.out.println("Linha removida!");

        } catch (NumberFormatException e) {

            System.out.println("Digite um número válido.");

        }

    }

    // ABRIR ARQUIVO
    public static void abrirArquivo() {

        System.out.print("Nome do arquivo: ");
        String nome = ler.nextLine();

        if (nome.isEmpty()) {

            System.out.println("Arquivo sem nome!");
            return;

        }

        try {

            BufferedReader br = new BufferedReader(new FileReader(nome));

            texto.clear();

            String linha;

            while ((linha = br.readLine()) != null) {
                texto.add(linha);
            }

            br.close();

            nomeArquivo = nome;
            alterado = false;

            System.out.println("Arquivo carregado com sucesso!");

        } catch (FileNotFoundException e) {

            System.out.println("Arquivo não encontrado!");

        } catch (IOException e) {

            System.out.println("Erro ao ler o arquivo!");

        }

    }

    // SALVAR
    public static void salvarArquivo() {

        try {

            if (nomeArquivo.isEmpty()) {

                System.out.print("Digite o nome do arquivo: ");
                nomeArquivo = ler.nextLine();

                if (nomeArquivo.isEmpty()) {

                    System.out.println("Arquivo sem nome!");
                    return;

                }

            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo));

            for (String linha : texto) {

                bw.write(linha);
                bw.newLine();

            }

            bw.close();

            alterado = false;

            System.out.println("Arquivo salvo com sucesso!");

        } catch (IOException e) {

            System.out.println("Falha ao salvar o arquivo!");

        }

    }

    // SAIR
    public static void sairPrograma() {

        if (alterado) {

            System.out.println("O texto foi alterado e ainda não foi salvo.");
            System.out.print("Deseja salvar? (s/n): ");

            String resposta = ler.nextLine();

            if (resposta.equalsIgnoreCase("s")) {

                salvarArquivo();

            }

        }

        System.out.println("Programa encerrado.");

    }

}
