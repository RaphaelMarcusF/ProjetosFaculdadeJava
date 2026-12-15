import java.util.ArrayList;
import java.util.List;

public class Simulador {

    public static final int MAX_PEDIDOS = 40;

    private final List<Formula> formulasDosPedidos; 
    private final int numeroVeiculos;

    public Simulador(List<Formula> formulasDosPedidos, int numeroVeiculos) {
        if (formulasDosPedidos.isEmpty()) {
            throw new IllegalArgumentException("É preciso ter pelo menos 1 pedido.");
        }
        if (formulasDosPedidos.size() > MAX_PEDIDOS) {
            throw new IllegalArgumentException("O máximo é " + MAX_PEDIDOS + " pedidos.");
        }
        if (numeroVeiculos <= 0) {
            throw new IllegalArgumentException("É preciso ter pelo menos 1 veículo.");
        }
        this.formulasDosPedidos = formulasDosPedidos;
        this.numeroVeiculos = numeroVeiculos;
    }

    public ResultadoSimulacao simular(boolean usarPrioridade, String titulo) {
        FilaCircular<PedidoConcreto> filaPedidos = new FilaCircular<>(MAX_PEDIDOS);
        List<PedidoConcreto> todosPedidos = new ArrayList<>();
        for (int i = 0; i < formulasDosPedidos.size(); i++) {
            PedidoConcreto p = new PedidoConcreto(i + 1, formulasDosPedidos.get(i));
            filaPedidos.enfileirar(p);
            todosPedidos.add(p);
        }

        Veiculo[] veiculos = new Veiculo[numeroVeiculos];
        for (int i = 0; i < numeroVeiculos; i++) {
            veiculos[i] = new Veiculo(i + 1);
        }

        Silo[] silos = new Silo[Componente.values().length];
        for (Componente c : Componente.values()) {
            silos[c.ordinal()] = new Silo(c, numeroVeiculos);
        }

        int tempo = 0;
        int concluidos = 0;
        int total = todosPedidos.size();

        while (concluidos < total) {
            for (Veiculo v : veiculos) {
                if (v.estaLivre() && !filaPedidos.estaVazia()) {
                    PedidoConcreto p = filaPedidos.desenfileirar();
                    p.iniciar(tempo, v.getId());
                    v.receberPedido(p);
                    encaminhar(v, silos, usarPrioridade);
                }
            }

            for (Silo s : silos) {
                s.iniciarProximo();
            }

            tempo++;
            for (Silo s : silos) {
                Veiculo terminou = s.passarUmSegundo();
                if (terminou != null) {
                    terminou.marcarCarregado(s.getComponente());
                    if (terminou.terminouCarregamento()) {
                        PedidoConcreto p = terminou.liberar();
                        p.finalizar(tempo);
                        concluidos++;
                    } else {
                        encaminhar(terminou, silos, usarPrioridade);
                    }
                }
            }
        }

        return new ResultadoSimulacao(titulo, tempo, numeroVeiculos, todosPedidos, silos);
    }

    private void encaminhar(Veiculo v, Silo[] silos, boolean usarPrioridade) {
        Silo escolhido = null;
        for (Silo s : silos) {
            if (v.precisa(s.getComponente())) {
                if (escolhido == null || s.getCargaPrevista() < escolhido.getCargaPrevista()) {
                    escolhido = s;
                }
            }
        }
        boolean prioritario = usarPrioridade && v.temAguaECimento();
        escolhido.entrarNaFila(v, prioritario);
    }
}
