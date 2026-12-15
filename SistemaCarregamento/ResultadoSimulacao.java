import java.util.List;

public class ResultadoSimulacao {

    public static final int SEGUNDOS_POR_DIA = 24 * 3600;

    private final String titulo;
    private final int tempoTotal;
    private final int numeroVeiculos;
    private final List<PedidoConcreto> pedidos;
    private final Silo[] silos;

    public ResultadoSimulacao(String titulo, int tempoTotal, int numeroVeiculos,
                              List<PedidoConcreto> pedidos, Silo[] silos) {
        this.titulo = titulo;
        this.tempoTotal = tempoTotal;
        this.numeroVeiculos = numeroVeiculos;
        this.pedidos = pedidos;
        this.silos = silos;
    }

    public String getTitulo() { return titulo; }
    public int getTempoTotal() { return tempoTotal; }

    public double getTempoMedioPorPedido() {
        int soma = 0;
        for (PedidoConcreto p : pedidos) {
            soma += p.getDuracao();
        }
        return (double) soma / pedidos.size();
    }

    public Silo getGargalo() {
        Silo maior = silos[0];
        for (Silo s : silos) {
            if (s.getSegundosOcupado() > maior.getSegundosOcupado()) {
                maior = s;
            }
        }
        return maior;
    }

    public int getTempoMinimoTeorico() {
        return getGargalo().getSegundosOcupado();
    }

    public double getEficiencia() {
        return 100.0 * getTempoMinimoTeorico() / tempoTotal;
    }

    public double getPedidosPorDia() {
        return (double) pedidos.size() * SEGUNDOS_POR_DIA / tempoTotal;
    }

    public static String formatar(int segundos) {
        int h = segundos / 3600;
        int m = (segundos % 3600) / 60;
        int s = segundos % 60;
        return String.format("%dh%02dmin%02ds", h, m, s);
    }

    public void imprimir(boolean mostrarPedidos) {
        System.out.println("==================================================");
        System.out.println(titulo);
        System.out.println("==================================================");

        if (mostrarPedidos) {
            System.out.println("Pedido | Fórmula                        | Veículo | Início | Fim  | Duração");
            for (PedidoConcreto p : pedidos) {
                System.out.printf("%6d | %-30s | %7d | %6d | %4d | %5d s%n",
                        p.getId(), p.getFormula().getNome(), p.getVeiculoId(),
                        p.getInstanteInicio(), p.getInstanteFim(), p.getDuracao());
            }
            System.out.println();
        }

        System.out.println("Veículos na frota................: " + numeroVeiculos);
        System.out.println("Pedidos atendidos................: " + pedidos.size());
        System.out.println("Tempo total......................: " + tempoTotal + " s (" + formatar(tempoTotal) + ")");
        System.out.printf("Tempo médio por pedido...........: %.1f s%n", getTempoMedioPorPedido());
        System.out.println("Menor tempo possível (gargalo)...: " + getTempoMinimoTeorico() + " s");
        System.out.printf("Eficiência (mínimo / real).......: %.1f %%%n", getEficiencia());
        System.out.printf("Estimativa em 24 h (86.400 s)....: %.0f pedidos por dia%n", getPedidosPorDia());
        System.out.println();
        System.out.println("Uso de cada silo:");
        for (Silo s : silos) {
            System.out.printf("  %-8s: %4d s trabalhando (%.1f %% do tempo) | %d atendimentos%n",
                    s.getComponente().getNome(), s.getSegundosOcupado(),
                    100.0 * s.getSegundosOcupado() / tempoTotal, s.getAtendimentos());
        }
        System.out.println("  Gargalo: silo de " + getGargalo().getComponente().getNome());
        System.out.println();
    }
}
