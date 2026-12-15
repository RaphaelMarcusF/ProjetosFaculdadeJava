public class Formula {

    private final String nome;
    private final int[] quantidades = new int[Componente.values().length];

    public Formula(String nome, int agua, int cimento, int areia, int pedra) {
        if (agua <= 0) {
            throw new IllegalArgumentException("A água é obrigatória (use um valor maior que zero).");
        }
        if (cimento <= 0) {
            throw new IllegalArgumentException("O cimento é obrigatório (use um valor maior que zero).");
        }
        if (areia < 0 || pedra < 0) {
            throw new IllegalArgumentException("Areia e pedra não podem ser negativas (use 0 para não usar).");
        }
        this.nome = nome;
        quantidades[Componente.AGUA.ordinal()] = agua;
        quantidades[Componente.CIMENTO.ordinal()] = cimento;
        quantidades[Componente.AREIA.ordinal()] = areia;
        quantidades[Componente.PEDRA.ordinal()] = pedra;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade(Componente c) {
        return quantidades[c.ordinal()];
    }

    public boolean usa(Componente c) {
        return getQuantidade(c) > 0;
    }

    public int getTempoTotal() {
        int soma = 0;
        for (int q : quantidades) {
            soma += q;
        }
        return soma;
    }

    @Override
    public String toString() {
        return nome + " [água=" + getQuantidade(Componente.AGUA)
                + ", cimento=" + getQuantidade(Componente.CIMENTO)
                + ", areia=" + getQuantidade(Componente.AREIA)
                + ", pedra=" + getQuantidade(Componente.PEDRA) + "]";
    }
}
