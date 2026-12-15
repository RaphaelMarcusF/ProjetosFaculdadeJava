import java.util.Arrays;

public class Veiculo {

    private final int id;
    private PedidoConcreto pedidoAtual;                                   
    private final boolean[] carregado = new boolean[Componente.values().length]; 

    public Veiculo(int id) {
        this.id = id;
    }

    public int getId() { return id; }

    public boolean estaLivre() {
        return pedidoAtual == null;
    }

    public PedidoConcreto getPedidoAtual() {
        return pedidoAtual;
    }

    public void receberPedido(PedidoConcreto pedido) {
        if (!estaLivre()) {
            throw new IllegalStateException("O veículo " + id + " já está carregando outro produto.");
        }
        pedidoAtual = pedido;
        Arrays.fill(carregado, false);
    }

    public boolean precisa(Componente c) {
        return pedidoAtual != null
                && pedidoAtual.getFormula().usa(c)
                && !carregado[c.ordinal()];
    }

    public void marcarCarregado(Componente c) {
        carregado[c.ordinal()] = true;
    }

    public boolean temAguaECimento() {
        return carregado[Componente.AGUA.ordinal()] && carregado[Componente.CIMENTO.ordinal()];
    }

    public boolean terminouCarregamento() {
        for (Componente c : Componente.values()) {
            if (precisa(c)) {
                return false;
            }
        }
        return true;
    }

    public PedidoConcreto liberar() {
        PedidoConcreto concluido = pedidoAtual;
        pedidoAtual = null;
        return concluido;
    }
}
