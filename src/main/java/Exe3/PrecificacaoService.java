package Exe3;

public class PrecificacaoService {

    // Constantes para eliminar "Magic Numbers"
    private static final int CLIENTE_PADRAO = 1;
    private static final int CLIENTE_VIP = 2;

    private static final double DESCONTO_PADRAO = 0.10;
    private static final double DESCONTO_VIP = 0.15;
    private static final double DESCONTO_FERIADO = 0.05;

    public double calcularPrecoFinal(double precoBase, int tipoCliente, boolean isFeriado) {
        double descontoCliente = obterDescontoPorCliente(tipoCliente);
        double descontoSazonal = obterDescontoSazonal(isFeriado);

        double descontoTotal = descontoCliente + descontoSazonal;

        return aplicarDesconto(precoBase, descontoTotal);
    }
    // Metodo auxiliar 1: Isola a regra de fidelidade do cliente
    private double obterDescontoPorCliente(int tipoCliente) {
        if (tipoCliente == CLIENTE_VIP) {
            return DESCONTO_VIP;
        }
        if (tipoCliente == CLIENTE_PADRAO) {
            return DESCONTO_PADRAO;
        }
        return 0.0;
    }
    // Metodo auxiliar 2: Isola a regra de datas especiais
    private double obterDescontoSazonal(boolean isFeriado) {
        return isFeriado ? DESCONTO_FERIADO : 0.0;
    }
    // Metodo auxiliar 3: Explicita a fórmula matemática
    private double aplicarDesconto(double valor, double taxaDesconto) {
        double fatorMultiplicacao = 1.0 - taxaDesconto;
        return valor * fatorMultiplicacao;
    }
}

