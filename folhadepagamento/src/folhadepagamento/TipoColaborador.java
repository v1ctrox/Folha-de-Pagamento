package folhadepagamento;

public enum TipoColaborador {
    PADRAO("Padrão"),
    COMISSIONADO("Comissionado"),
    PRODUCAO("Produção");

    private final String descricao;

    TipoColaborador(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }

}
