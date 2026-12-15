public class Silo {

    private final Componente componente;
    private final FilaCircular<Veiculo> filaPrioridade;
    private final FilaCircular<Veiculo> filaNormal;

    private Veiculo veiculoAtual;    
    private int segundosRestantes;  
    private int cargaPrevista;       
    private int segundosOcupado;     
    private int atendimentos;         

    public Silo(Componente componente, int capacidadeFilas) {
        this.componente = componente;
        this.filaPrioridade = new FilaCircular<>(capacidadeFilas);
        this.filaNormal = new FilaCircular<>(capacidadeFilas);
    }

    public Componente getComponente() { return componente; }
    public int getCargaPrevista() { return cargaPrevista; }
    public int getSegundosOcupado() { return segundosOcupado; }
    public int getAtendimentos() { return atendimentos; }

    /** Veículo entra na fila deste silo. */
    public void entrarNaFila(Veiculo v, boolean prioritario) {
        if (prioritario) {
            filaPrioridade.enfileirar(v);
        } else {
            filaNormal.enfileirar(v);
        }
        cargaPrevista += quantidadeDe(v);
    }

    public void iniciarProximo() {
        if (veiculoAtual != null) {
            return; 
        }
        if (!filaPrioridade.estaVazia()) {
            veiculoAtual = filaPrioridade.desenfileirar();
        } else if (!filaNormal.estaVazia()) {
            veiculoAtual = filaNormal.desenfileirar();
        } else {
            return;
        }
        segundosRestantes = quantidadeDe(veiculoAtual);
        atendimentos++;
    }

    public Veiculo passarUmSegundo() {
        if (veiculoAtual == null) {
            return null;
        }
        segundosRestantes--;
        segundosOcupado++;
        cargaPrevista--;
        if (segundosRestantes == 0) {
            Veiculo terminou = veiculoAtual;
            veiculoAtual = null;
            return terminou;
        }
        return null;
    }

    private int quantidadeDe(Veiculo v) {
        return v.getPedidoAtual().getFormula().getQuantidade(componente);
    }
}
