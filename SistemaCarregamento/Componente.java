public enum Componente {
    AGUA("Água"),
    CIMENTO("Cimento"),
    AREIA("Areia"),
    PEDRA("Pedra");

    private final String nome;

    Componente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
