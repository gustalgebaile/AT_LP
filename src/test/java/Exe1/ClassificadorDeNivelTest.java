package Exe1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassificadorDeNivelTest {

    private final ClassificadorDeNivel classificador = new ClassificadorDeNivel();

    @Test
    void deveClassificarComoAltoQuandoValorMaiorQueDez() {
        // Cenário: Valor 11 (acima do limite)
        String resultado = classificador.classificar(11);
        assertEquals("ALTO", resultado, "Valores acima de 10 devem ser ALTO");
    }

    @Test
    void deveClassificarComoMedioQuandoValorIgualADez() {
        // Cenário: Valor exato 10 (nova regra)
        String resultado = classificador.classificar(10);
        assertEquals("MÉDIO", resultado, "Valor 10 deve ser MÉDIO");
    }

    @Test
    void deveClassificarComoBaixoQuandoValorMenorQueDez() {
        // Cenário: Valor 9 (abaixo do limite)
        String resultado = classificador.classificar(9);
        assertEquals("BAIXO", resultado, "Valores abaixo de 10 devem ser BAIXO");
    }

    @Test
    void deveIdentificarCasoRaro() {
        // Cenário: Código de erro legado/específico
        String resultado = classificador.classificar(-9999);
        assertEquals("CASO RARO", resultado, "Deve identificar o código especial -9999");
    }
}
