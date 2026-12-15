public class PedidoConcreto {

    private final int id;
    private final Formula formula;
    private int instanteInicio = -1;
    private int instanteFim = -1;
    private int veiculoId = -1;

    public PedidoConcreto(int id, Formula formula) {
        this.id = id;
        this.formula = formula;
    }

    public void iniciar(int instante, int veiculoId) {
        this.instanteInicio = instante;
        this.veiculoId = veiculoId;
    }

    public void finalizar(int instante) {
        this.instanteFim = instante;
    }

    public int getId() { return id; }
    public Formula getFormula() { return formula; }
    public int getInstanteInicio() { return instanteInicio; }
    public int getInstanteFim() { return instanteFim; }
    public int getVeiculoId() { return veiculoId; }

    public int getDuracao() {
        return instanteFim - instanteInicio;
    }
}
