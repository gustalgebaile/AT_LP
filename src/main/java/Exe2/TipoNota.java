package Exe2;

public enum TipoNota {
    SIMPLES(1, "Simples"),
    COM_IMPOSTO(2, "Com imposto"),
    DESCONHECIDO(0, "Desconhecido");

    private final int codigo;
    private final String descricao;

    TipoNota(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static TipoNota fromCodigo(int codigo) {
        for (TipoNota tipo : values()) {
            if (tipo.codigo == codigo) {
                return tipo;
            }
        }
        return DESCONHECIDO;
    }
}

