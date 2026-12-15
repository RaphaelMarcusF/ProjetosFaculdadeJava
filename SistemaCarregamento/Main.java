import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Simulador de carregamento de concreto ===");
        System.out.println("1- Usar dados de exemplo");
        System.out.println("2- Digitar minhas fórmulas e pedidos");
        int opcao = lerInteiro("Escolha (1 ou 2): ", 1, 2);

        List<Formula> pedidos;
        int veiculos;

        if (opcao == 1) {
            pedidos = criarPedidosDeExemplo();
            veiculos = 3;
            System.out.println("Usando 40 pedidos de exemplo e 3 veículos.\n");
        } else {
            List<Formula> formulas = lerFormulas();
            pedidos = lerPedidos(formulas);
            veiculos = lerInteiro("Quantos veículos (1 a 20)? ", 1, 20);
        }

        Simulador simulador = new Simulador(pedidos, veiculos);
        ResultadoSimulacao semPrioridade =
                simulador.simular(false, "SIMULAÇÃO 1- SEM regra de prioridade");
        ResultadoSimulacao comPrioridade =
                simulador.simular(true, "SIMULAÇÃO 2- COM prioridade (água + cimento)");

        semPrioridade.imprimir(false);
        comPrioridade.imprimir(true);
        compararResultados(semPrioridade, comPrioridade, pedidos);
    }

   
    private static List<Formula> criarPedidosDeExemplo() {
        Formula[] modelos = {
            new Formula("C20 Padrão", 12, 18, 30, 40),
            new Formula("C25 Estrutural", 10, 25, 25, 35),
            new Formula("Argamassa (sem pedra)", 15, 20, 40, 0),
            new Formula("Concreto Drenante (sem areia)", 10, 20, 0, 50)
        };
        List<Formula> pedidos = new ArrayList<>();
        for (int i = 0; i < Simulador.MAX_PEDIDOS; i++) {
            pedidos.add(modelos[i % modelos.length]); 
        }
        return pedidos;
    }

    
    private static List<Formula> lerFormulas() {
        int quantidade = lerInteiro("Quantas fórmulas diferentes (1 a 10)? ", 1, 10);
        List<Formula> formulas = new ArrayList<>();
        for (int i = 1; i <= quantidade; i++) {
            System.out.println("\n--- Fórmula " + i + " ---");
            while (true) {
                System.out.print("Nome: ");
                String nome = entrada.nextLine().trim();
                if (nome.isEmpty()) {
                    nome = "Fórmula " + i;
                }
                int agua = lerInteiro("Água (obrigatória, > 0): ", 0, 100000);
                int cimento = lerInteiro("Cimento (obrigatório, > 0): ", 0, 100000);
                int areia = lerInteiro("Areia (0 se não usar): ", 0, 100000);
                int pedra = lerInteiro("Pedra (0 se não usar): ", 0, 100000);
                try {
                    formulas.add(new Formula(nome, agua, cimento, areia, pedra));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage() + " Digite a fórmula de novo.");
                }
            }
        }
        return formulas;
    }

   
    private static List<Formula> lerPedidos(List<Formula> formulas) {
        int[] restante = new int[formulas.size()];
        int usados = 0;
        System.out.println("\nO total de pedidos não pode passar de " + Simulador.MAX_PEDIDOS + ".");
        for (int i = 0; i < formulas.size(); i++) {
            int disponivel = Simulador.MAX_PEDIDOS - usados;
            if (disponivel == 0) {
                break;
            }
            restante[i] = lerInteiro("Pedidos da fórmula \"" + formulas.get(i).getNome()
                    + "\" (0 a " + disponivel + "): ", 0, disponivel);
            usados += restante[i];
        }
        if (usados == 0) {
            System.out.println("Nenhum pedido informado. Vou usar 1 pedido da primeira fórmula.");
            restante[0] = 1;
        }

       
        List<Formula> pedidos = new ArrayList<>();
        boolean aindaTem = true;
        while (aindaTem) {
            aindaTem = false;
            for (int i = 0; i < formulas.size(); i++) {
                if (restante[i] > 0) {
                    pedidos.add(formulas.get(i));
                    restante[i]--;
                    aindaTem = true;
                }
            }
        }
        return pedidos;
    }

    
    private static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            String texto = entrada.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("Digite um número entre " + minimo + " e " + maximo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Isso não é um número inteiro válido.");
            }
        }
    }

    
    private static void compararResultados(ResultadoSimulacao sem, ResultadoSimulacao com,
                                           List<Formula> pedidos) {
        System.out.println("==================================================");
        System.out.println("COMPARAÇÃO");
        System.out.println("==================================================");
        
        int sequencial = 0;
        for (Formula f : pedidos) {
            sequencial += f.getTempoTotal();
        }
        System.out.println("Um veículo por vez (sem paralelismo): " + sequencial + " s ("
                + ResultadoSimulacao.formatar(sequencial) + ")");
        System.out.println("Sem prioridade: " + sem.getTempoTotal() + " s ("
                + ResultadoSimulacao.formatar(sem.getTempoTotal()) + ")");
        System.out.println("Com prioridade: " + com.getTempoTotal() + " s ("
                + ResultadoSimulacao.formatar(com.getTempoTotal()) + ")");
        int diferenca = sem.getTempoTotal() - com.getTempoTotal();
        if (diferenca > 0) {
            System.out.printf("A prioridade economizou %d s (%.1f %%).%n",
                    diferenca, 100.0 * diferenca / sem.getTempoTotal());
        } else if (diferenca == 0) {
            System.out.println("Neste cenário o tempo total ficou igual.");
        } else {
            System.out.println("Neste cenário a prioridade ficou " + (-diferenca) + " s mais lenta.");
        }
        System.out.printf("Redução do tempo vs. um veículo por vez: %.1f %%%n",
                100.0 * (sequencial - com.getTempoTotal()) / sequencial);
        System.out.printf("Tempo médio por pedido: %.1f s (sem) x %.1f s (com)%n",
                sem.getTempoMedioPorPedido(), com.getTempoMedioPorPedido());
        System.out.printf("Pedidos por dia (24 h): %.0f (sem) x %.0f (com)%n",
                sem.getPedidosPorDia(), com.getPedidosPorDia());
    }
}
