package Exe1;

public class ClassificadorDeNivel {

    private static final int LIMITE_ALTO = 10;
    private static final int CODIGO_CASO_RARO = -9999;

    public String classificar(int valor) {
        if (valor == CODIGO_CASO_RARO) {
            return "CASO RARO";
        }

        if (valor > LIMITE_ALTO) {
            return "ALTO";
        }

        if (valor == LIMITE_ALTO) {
            return "MÉDIO"; // Novo comportamento implementado
        }

        return "BAIXO";
    }

}
